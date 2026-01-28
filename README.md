While implementing Eureka, make sure in POM, the version is set to 3.5.8

make the webmvc in to web 

add <spring-cloud.version>2025.0.1</spring-cloud.version> in properties 

add a new depenendency 

<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    	</dependency>	


Add new artifact id <artifactId>spring-boot-starter-test</artifactId>

Add new depenendency management 

	<dependencyManagement>
    <dependencies>
      <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-dependencies</artifactId>
        <version>${spring-cloud.version}</version>
        <type>pom</type>
        <scope>import</scope>
      </dependency>
    </dependencies>
  </dependencyManagement>


and in application.properties, add 

eureka.client.serviceUrl.defaultZone=http://localhost:8083/eureka


CHANGES MADE ON 28TH JAN before push 
change the type of variable studentId from long to int 
changes version of springboot to 3.5.9
Removed an extra bean RestTemplate initialisation from JavaConsumerApplication.java
Removed hardcoding from producerBase Url in the Controller
changed spring.application.name to match that which is produced in Eureka