

SELECT * FROM public.books

AlTER TABLE books ADD COLUMN search_vector tsvector;

UPDATE books SET search_vector =
    setweight(to_tsvector('english', coalesce(title,'')), 'A') ||
    setweight(to_tsvector('english', coalesce(description,'')), 'B') ||
    setweight(to_tsvector('english', coalesce(isbn,'')), 'C');


SELECT to_tsvector('english', 'Introduction to Algorithms');

SELECT title, ts_rank(search_vector, to_tsquery('english', 'algorithms | design')) as rank
FROM books
WHERE search_vector @@ to_tsquery('english', 'algorithms | design')
ORDER BY rank DESC;

##Commands to keep track
-mvn clean install && mvn spring-boot:run
-mvn spring-boot:run
-docker-compose up -d
-docker ps
-docker-compose down -v
-docker exec -it <container_id> bash
-docker exec -it library-db psql -U admin -d library

- docker pull dpage/pgadmin4
- docker run -p 80:80 -e 'PGADMIN_DEFAULT_EMAIL=user@domain.com' -e 'PGADMIN_DEFAULT_PASSWORD=SuperSecret' --name pgadmin --network book-search-network -d dpage/pgadmin4
-docker logs library-db