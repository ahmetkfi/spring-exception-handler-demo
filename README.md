# Exception Handler Demo (Spring Boot)

Bu proje, Spring Boot uygulamalarinda **merkezi hata yonetimi (global exception handling)** yapisini ogretmek icin hazirlanmis bir demo projedir.

Temel amac:
- Controller/Service katmaninda firlatilan hatalari tek noktada yakalamak
- Tutarli bir `ErrorResponse` formati donmek
- Hata kodlarini (`ErrorCode`) merkezi bir enum ile yonetmek
- Validation, type mismatch, invalid JSON gibi yaygin API hatalarini standartlastirmak

## Neler Ogreneceksiniz?

Bu projeyi incelerken su sorularin cevabini net gorebilirsiniz:
- Custom exception siniflari nasil tasarlanir?
- Tum exception'lari tek bir `@RestControllerAdvice` sinifinda nasil yonetiriz?
- Hata kodu + HTTP status + mesaj birlikteligi nasil korunur?
- Validation hatalari client'a detayli olarak nasil donulur?

## Teknolojiler

- Java 21
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Spring Validation
- PostgreSQL
- Lombok
- Springdoc OpenAPI (Swagger UI)
- Gradle

## Proje Yapisi

```text
src/main/java/com/ahmetkfi/exception_handler_demo
├── controller
│   └── UserController
├── service
│   └── UserService
├── repository
│   └── UserRepository
├── model
│   └── User
├── dto
│   ├── request
│   ├── response
│   └── enums (ErrorCode)
└── exception
    ├── base (BaseException ve alt soyut siniflar)
    ├── UserNotFoundException, UserAlreadyExistsException, ...
    └── handler
        └── GlobalExceptionHandler
```

## Hata Yonetimi Mimarisi (Kisa Ozet)

1. Service katmaninda bir is kurali ihlali olursa custom exception firlatilir.  
   Ornek: email zaten varsa `UserAlreadyExistsException`.
2. Bu exception, `GlobalExceptionHandler` icindeki ilgili `@ExceptionHandler` metodu tarafindan yakalanir.
3. Handler, standart bir `ErrorResponse` olusturur.
4. Client her zaman tutarli bir JSON hata cevabi alir.

## ErrorResponse Formati

Hata cevabi asagidaki gibi doner:

```json
{
  "status": 404,
  "code": "USER_001",
  "message": "User with id 99 not found",
  "timestamp": "2026-06-05T13:30:12.123"
}
```

Validation hatalarinda ek olarak `errors` alani da gelir:

```json
{
  "status": 400,
  "code": "GLOBAL_003",
  "message": "Validation failed",
  "timestamp": "2026-06-05T13:30:12.123",
  "errors": [
    {
      "field": "name",
      "rejectedValue": "",
      "message": "Name must not be blank"
    }
  ]
}
```

## API Endpoint'leri

Base path: `/api/v1/users`

- `GET /api/v1/users` -> Tum kullanicilari getirir
- `GET /api/v1/users/{id}` -> ID'ye gore kullanici getirir
- `GET /api/v1/users/email/{email}` -> Email'e gore kullanici getirir
- `POST /api/v1/users` -> Yeni kullanici olusturur
- `PUT /api/v1/users/{id}` -> Kullanici gunceller
- `DELETE /api/v1/users/{id}` -> Kullanici siler

## Kurulum

### 1) Gereksinimler

- JDK 21
- PostgreSQL (calisir durumda)

### 2) Veritabani hazirligi

`application.yml` dosyasinda varsayilan baglanti:

- DB: `exception_handler_db`
- URL: `jdbc:postgresql://localhost:5432/exception_handler_db`
- Username: `user`
- Password: `password`

Kendi ortaminiza gore bu degerleri guncelleyin.

### 3) Uygulamayi calistirma

Mac/Linux:

```bash
./gradlew bootRun
```

Windows:

```bash
gradlew.bat bootRun
```

Uygulama varsayilan olarak `8080` portunda ayaga kalkar.

## Swagger UI

Uygulama ayaga kalkinca Swagger UI uzerinden endpoint'leri test edebilirsiniz:

- [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

## Ogrenme Odakli Test Senaryolari

Asagidaki denemeler, exception handling akisinin nasil calistigini net gosterir:

1. **Kayit olmayan ID**
   - `GET /api/v1/users/9999`
   - Beklenen: `404 USER_001`

2. **Ayni email ile tekrar kayit**
   - Bir kullanici olusturun, sonra ayni email ile tekrar `POST` atın
   - Beklenen: `409 USER_002`

3. **Validation hatasi**
   - `POST /api/v1/users` isteginde `name` alanini bos gonderin
   - Beklenen: `400 GLOBAL_003` + `errors` listesi

4. **Hatali path variable tipi**
   - `GET /api/v1/users/abc`
   - Beklenen: `400 GLOBAL_005`

5. **Invalid JSON**
   - Eksik/bozuk JSON body gonderin
   - Beklenen: `400 GLOBAL_004`

6. **Yanlis HTTP metodu**
   - Ornegin sadece `GET` bekleyen endpoint'e `PATCH` atin
   - Beklenen: `405 GLOBAL_007`

## Projeyi Gelistirmek Icin Fikirler

- Hata mesajlarini i18n (TR/EN) destekli hale getirme
- Correlation/request ID ekleyerek log ve response baglama
- Ortak bir `ApiResponse<T>` yapisina gecme
- Exception handling icin unit + integration testleri artirma

## Notlar

- Bu repo bir egitim demosudur; production ortami icin:
  - hassas bilgileri (`username/password`) kod icinde tutmayin
  - environment variable / secret manager kullanin
  - detayli hata mesajlarini dis dunyaya kontrollu acin
