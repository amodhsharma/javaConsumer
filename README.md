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