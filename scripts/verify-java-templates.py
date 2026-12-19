"""Compile the Java file templates using the same API set as the Kotlin fixture."""
from pathlib import Path
import re

root = Path(__file__).resolve().parents[1]
templates = root / 'src/main/resources/fileTemplates/j2ee'
out = root / 'build/java-template-fixture'
out.mkdir(parents=True, exist_ok=True)
deps = ['inject','rest','rest-client','persistence','websockets','rabbitmq','kafka','ibmmq','graphql',
        'hazelcast','health','vertx','mail-client','web-services','runtime-autoconfigure','service-registry','web']
(out / 'pom.xml').write_text("""<project xmlns="http://maven.apache.org/POM/4.0.0">
<modelVersion>4.0.0</modelVersion><groupId>fixture</groupId><artifactId>java-templates</artifactId><version>1</version>
<properties><maven.compiler.release>25</maven.compiler.release></properties>
<repositories><repository><id>guicednet-snapshots</id><url>https://maven.guiced.net/snapshots/</url>
<releases><enabled>false</enabled></releases><snapshots><enabled>true</enabled></snapshots></repository></repositories>
<dependencies>""" + ''.join('<dependency><groupId>com.guicedee</groupId><artifactId>' + dep + '</artifactId><version>2.8.0-SNAPSHOT</version></dependency>' for dep in deps) +
'</dependencies></project>')
def render(template, name, package):
    text = template.read_text(encoding='utf-8')
    text = re.sub(r'^#if .*?\)package .*?#end', 'package ' + package + ';', text)
    text = text.replace('#parse("File Header.java")','')
    values = dict(PACKAGE_NAME=package, NAME=name, SERVICE_NAME=name, INTERFACE_NAME=name+'Contract',
                  DATABASE_TYPE='postgresql', MAX_POOL_SIZE='8', GRPC_PORT='9090', PROXY_PORT='8080',
                  ORIGIN_PORT='8081', REDIS_PORT='6379', REDIS_DATABASE='0', RABBIT_PORT='5672')
    text = re.sub(r'\$\{([A-Z_]+)\}',lambda m: values.get(m[1], 'example'),text)
    dest = out / 'src/main/java' / Path(*package.split('.'))
    dest.mkdir(parents=True, exist_ok=True)
    file = 'package-info' if '@' in text.split('package ')[0] else name
    (dest / (file+'.java')).write_text(text,encoding='utf-8')
    if template.name == 'GuicedEESoapServiceImpl.java.ft':
        (dest / (name+'Contract.java')).write_text('package '+package+'; interface '+name+'Contract { String hello(String name); }')
for template in sorted(templates.glob('*.java.ft')):
    stem = template.name.split('.')[0]
    name = stem + 'Example'
    package = 'fixture.' + name.lower()
    render(template,name,package)
    if stem in ('GuicedEERestService', 'GuicedEERestServiceWithSession'):
        service = 'GuicedEERestServiceImpl' + ('WithSessionParam' if stem.endswith('Session') else '')
        render(templates / (service+'.java.ft'),name+'Service',package)
