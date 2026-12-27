# TransitTrack

A web-based city bus tracking and ETA (estimated time of arrival) system. Passengers can search buses between stops, see the live bus location on a map, and view the estimated arrival time at each stop.

## Features
- Passenger search for buses by source and destination stop
- Live bus tracking on an OpenStreetMap map (Leaflet.js)
- ETA calculation using the Haversine distance formula
- Driver and conductor dashboards that share live location
- Automatic fallback from driver location to conductor location if the driver's data is stale
- Admin management of buses, routes, stops, drivers, conductors and assignments
- Shift-based assignments (morning and evening)

## Tech Stack
| Layer | Technology |
|---|---|
| Backend | Java, Spring Boot, Spring Data JPA, Maven |
| Database | MySQL 8 |
| Frontend | HTML, CSS, JavaScript |
| Maps | Leaflet.js, OpenStreetMap |

## Database
Database name: `transittrack_new`
Tables: admin, driver, conductor, bus, route, stop, route_stop, assignment, live_location

## How to Run
1. Install Java, Maven and MySQL 8.
2. Create the database:
   ```sql
   CREATE DATABASE transittrack_new;
   ```
3. Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties` and put your own MySQL password in it.
4. Run the project:
   ```
   mvn spring-boot:run
   ```
5. Open http://localhost:8081 in your browser.

## Team
- Ankitha
- Anupriya
- Sudha K P

Guide: Prof. Reshmaranjita
Government Engineering College, Raichur
