# 🧩 ERD 설계

## 핵심 구조

* USER → ORDER → VOUCHER → STORE
* PRODUCT → ORDER_ITEM → VOUCHER

---

## 주요 테이블

### users

* id
* email
* password
* point

### products

* id
* name
* price

### orders

* id
* user_id
* status

### order_items

* id
* order_id
* product_id

### vouchers

* id
* code
* status
* store_id

---

## 설계 포인트

### 1. 주문 / 교환권 분리

* ORDER = 거래
* VOUCHER = 사용 권한

---

### 2. 옵션 구조

* product_option
* order_item_option

---

### 3. 포인트 이력

* point_history

---

## 핵심 관계

```plaintext
USER 1:N ORDER
ORDER 1:N ORDER_ITEM
ORDER 1:N VOUCHER
STORE 1:N VOUCHER
```
