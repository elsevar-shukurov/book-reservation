# Book Reservation System

Sadə Spring Boot tətbiqi. İstifadəçilər kitab rezervasiyası edə bilər, admin təsdiqləyir.

## Endpointlər
| Metod | Endpoint | İzah |
|-------|----------|------|
| POST | `/reservation?userId={id}&bookId={id}` | Rezervasiya yarat |
| PATCH | `/reservation?userId={id}&reservationId={id}` | Rezervasiyanı təsdiqlə (admin) |

## Qaydalar
- İstifadəçi **aktiv** olmalıdır
- Kitabın **availableCopies > 0** olmalıdır
- Bir istifadəçi maksimum **3 təsdiqlənmiş** rezervasiya edə bilər
- Rezervasiya **PENDING** statusunda yaranır
- Admin təsdiqlədikdə status **APPROVED** olur, kitabın surəti azalır

## Texnologiyalar
- Java 17
- Spring Boot (Web, Data JPA, Transactional)
- PostgreSQL
- Maven

## Necə işə salmaq
1. PostgreSQL database yaradın
2. `application.properties` faylına connection parametrlərini yazın
3. `mvn spring-boot:run`
