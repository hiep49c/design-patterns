# Iterator Pattern

## Định nghĩa
Iterator cung cấp cách **truy cập tuần tự** các phần tử của một collection mà **không lộ cấu trúc bên trong** (array, linked list, tree...).

## Khi nào sử dụng?
- Khi muốn duyệt collection mà không lộ cấu trúc dữ liệu
- Khi muốn hỗ trợ nhiều cách duyệt khác nhau trên cùng collection
- Khi muốn cung cấp interface thống nhất để duyệt các loại collection khác nhau

## Ví dụ thực tế
**Playlist nhạc** - Playlist có thể lưu bài hát trong array, linked list, hay bất kỳ cấu trúc nào. Iterator cho phép duyệt qua các bài hát mà không cần biết cấu trúc bên trong.

## Ưu điểm
- Tách biệt logic duyệt khỏi collection
- Hỗ trợ nhiều cách duyệt (tuần tự, ngược, ngẫu nhiên...)
- Tuân thủ Single Responsibility Principle

## Nhược điểm
- Quá mức cần thiết cho collection đơn giản
- Có thể kém hiệu quả hơn truy cập trực tiếp
