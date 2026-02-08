# Movie Booking Platform (Full)

## Run
1. docker-compose up -d
2. mvn spring-boot:run

## Test
GET http://localhost:8080/api/browse/shows
POST http://localhost:8080/api/bookings
{
  "showId": 1,
  "seatCount": 3
}
