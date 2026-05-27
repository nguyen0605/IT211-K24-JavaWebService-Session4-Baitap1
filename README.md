# Bai 1 - Bo suu tap phim cua toi o dau?

## Phan 1 - Phan tich logic

Client nhan ve chuoi dang `[Movie@3a1b2c3d, Movie@4f2e1a0b]` vi controller dang khai bao:

```java
public String getMovies() {
    ...
    return movies.toString();
}
```

`movies.toString()` khong tao JSON. No chi goi `toString()` cua `List`, sau do goi `toString()` cua tung object `Movie`. Neu class `Movie` khong override `toString()`, Java dung implementation mac dinh tu `Object`, co dang `TenClass@hashcode`.

Nguyen nhan goc re:

- Kieu tra ve cua API la `String`, khien Spring tra ve text thay vi serialize object.
- Code tu ep danh sach phim thanh chuoi bang `movies.toString()`.
- DTO `Movie` can co getter/record/public property de Jackson doc duoc du lieu va serialize thanh JSON.

## Phan 2 - Thuc thi

Da sua endpoint thanh:

```http
GET /api/v1/movies
```

Controller tra ve truc tiep `List<Movie>`. Spring Boot Web dung Jackson de serialize danh sach object thanh JSON hop le.

Vi du response:

```json
[
  {
    "movieId": "M001",
    "title": "Inception",
    "genre": "Sci-Fi",
    "rating": 8.8
  },
  {
    "movieId": "M002",
    "title": "Parasite",
    "genre": "Drama",
    "rating": 8.6
  }
]
```
