# Order Workflow API Testing

This is a **Markdown (.md)** guide for testing the Order workflow API.

---

## 📌 How to Test

### 1. Create Order

```http
POST http://localhost:8080/order/create
```

* Creates a new order in the database.
* Response includes the order ID and initial state (`NEW`).

### 2. Validate Order

```http
POST http://localhost:8080/order/{id}/event?event=VALIDATE
```

* Replace `{id}` with the actual order ID.
* Moves order state from `NEW` → `VALIDATED`.

### 3. Pay

```http
POST http://localhost:8080/order/{id}/event?event=PAY
```

* Moves order state from `VALIDATED` → `PAID`.
* Ensure the order is validated first.

### 4. Ship

```http
POST http://localhost:8080/order/{id}/event?event=SHIP
```

* Moves order state from `PAID` → `SHIPPED`.
* Ensure payment is completed before shipping.


---

> Note: Invalid transitions (e.g., trying to PAY an order in `NEW` state) are automatically blocked by Spring StateMachine.
