It's a copy of https://github.com/sgroschupf/zkclient that contains genesis-specific changes. To build it, please
use the following command that builds and installs binaries, sources and javadocs:
```shell script
mvn clean install -DskipTests
```

Deploy to nexus
```shell script
mvn clean deploy -DskipTests
```