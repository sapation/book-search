package com.webtech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App 
{
    public static void main( String[] args )
    {
        SpringApplication.run(App.class, args);
    }
}

//mvn clean install && mvn spring-boot:run
//mvn spring-boot:run
//docker-compose up -d
//docker ps
//docker-compose down -v
//docker exec -it <container_id> bash
//docker exec -it library-db psql -U admin -d library

// docker pull dpage/pgadmin4
// docker run -p 80:80 -e 'PGADMIN_DEFAULT_EMAIL=user@domain.com' -e 'PGADMIN_DEFAULT_PASSWORD=SuperSecret' --name pgadmin --network book-search-network -d dpage/pgadmin4
// docker logs library-db