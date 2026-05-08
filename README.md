# Book Reservation System

Spring Boot + JPA + PostgreSQL ilə kitab rezervasiya sistemi.

## Endpointlər
| Metod | Endpoint | İzah |
|-------|----------|------|
| POST | `/reservation?userId={id}&bookId={id}` | Rezervasiya yarat |
| PATCH | `/reservation?userId={id}&reservationId={id}` | Rezervasiyanı təsdiqlə (admin) |

## Funksionallıq
- İstifadəçi mövcud kitab üçün rezervasiya edə bilər
- Kitabın stokda olub-olmaması yoxlanılır
- İstifadəçi aktiv olmalıdır
- Bir istifadəçi maksimum 3 aktiv rezervasiya edə bilər
- Admin tərəfindən təsdiqlənməyən rezervasiyalar 2 saat sonra silinir
- Database scheması əl ilə yaradılıb (Liquibase yoxdur)

## Texnologiyalar
Java 17, Spring Boot (Web, Data JPA, Scheduler), PostgreSQL, Maven

## Necə işə salmaq
1. PostgreSQL-də database yaradın
2. `application.properties` faylında connection parametrlərini yazın
3. `mvn spring-boot:run`
