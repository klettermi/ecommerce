# 🔗 API 명세

## 공통 응답

```json
{
  "status": 200,
  "message": "SUCCESS",
  "data": {}
}
```

---

## 인증

```plaintext
Authorization: Bearer {access_token}
```

---

## 1. 회원

### POST /users/signup

회원가입

---

### POST /users/login

로그인

---

## 2. 상품

### GET /products

상품 목록 조회

---

### GET /products/{id}

상품 상세 조회

---

## 3. 주문

### POST /orders

주문 생성

---

### GET /orders

주문 목록

---

### POST /orders/{id}/cancel

주문 취소

---

## 4. 포인트

### POST /points/charge

포인트 충전

---

### GET /points/history

포인트 내역

---

## 5. 교환권

### GET /vouchers

교환권 목록

---

### POST /vouchers/use

교환권 사용

---

## 에러 코드

* INVALID_CREDENTIALS
* INSUFFICIENT_POINT
* OUT_OF_STOCK
* ALREADY_USED
