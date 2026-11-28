## To setup spring boot project

curl https://start.spring.io/starter.zip \
-d type=maven-project \
-d language=java \
-d bootVersion=4.0.0 \
-d baseDir=springboot-demo \
-d groupId=com.example \
-d artifactId=springboot-demo \
-d javaVersion=21 \
-d dependencies=web,devtools,lombok \
-o springboot-demo.zip
