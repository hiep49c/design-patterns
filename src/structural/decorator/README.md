# Decorator Pattern

## Định nghĩa
Decorator cho phép **thêm chức năng mới** cho đối tượng một cách linh hoạt bằng cách bọc đối tượng trong các lớp decorator, thay vì dùng kế thừa.

## Khi nào sử dụng?
- Khi muốn thêm chức năng cho đối tượng mà không sửa code gốc
- Khi muốn kết hợp nhiều chức năng một cách linh hoạt
- Khi kế thừa tạo ra quá nhiều subclass (class explosion)

## Ví dụ thực tế
**Đồ uống quán cà phê** - Một ly cà phê cơ bản có thể thêm sữa, đường, whipped cream... Mỗi topping thêm giá và mô tả. Decorator cho phép kết hợp tùy ý mà không cần tạo class cho mỗi combo.

## Sơ đồ

```
┌──────────────┐
│   Beverage   │  (Component Interface)
│──────────────│
│ + getDesc()  │
│ + cost()     │
└──────┬───────┘
       │ implements
  ┌────┴──────────────────────┐
  │                           │
┌─┴──────────┐    ┌───────────┴──────────┐
│ Espresso   │    │  BeverageDecorator   │  (Base Decorator)
│ Latte      │    │──────────────────────│
│ (Concrete) │    │ - beverage: Beverage │  ← Bọc đối tượng gốc
└────────────┘    └───────────┬──────────┘
                              │ extends
                    ┌─────────┼─────────┐
                    │         │         │
              ┌─────┴──┐ ┌───┴────┐ ┌──┴──────┐
              │  Milk  │ │ Sugar  │ │WhipCream│  (Concrete Decorators)
              └────────┘ └────────┘ └─────────┘
```

## Ưu điểm
- Linh hoạt hơn kế thừa (kết hợp tùy ý)
- Tuân thủ Single Responsibility Principle
- Thêm/bỏ chức năng tại runtime

## Nhược điểm
- Nhiều đối tượng nhỏ, khó debug
- Thứ tự decorator có thể ảnh hưởng kết quả
