BÀI 3: ĐỌC HIỂU & DÒ LỖI QUA PROMPT (PHÁT HIỆN ẢO GIÁC AI - HALLUCINATION)
1. Giải thích nguyên lý sinh lỗi ảo giác của AI

Hiện tượng Hallucination xảy ra khi AI tạo ra thông tin có vẻ hợp lý nhưng thực tế không tồn tại hoặc không chính xác.

Trong bài toán này, người dùng đã đưa vào Prompt một phương thức:

StringUtils.hasSpecialCharacters()

Tuy nhiên phương thức này không tồn tại trong thư viện Apache Commons Lang.

Do mô hình AI hoạt động dựa trên xác suất dự đoán từ tiếp theo thay vì kiểm tra trực tiếp tài liệu API chính thức, AI có thể suy luận rằng vì lớp StringUtils chứa nhiều hàm xử lý chuỗi nên phương thức hasSpecialCharacters() cũng tồn tại và sinh ra mã nguồn sử dụng phương thức đó.

Kết quả là mã nguồn được tạo ra sẽ không biên dịch được vì gọi tới một API không có thật.

Để hạn chế Hallucination, Prompt cần yêu cầu AI:

Chỉ sử dụng API chính thức và đã được kiểm chứng.
Giải thích cơ sở lựa chọn API.
Dẫn nguồn tài liệu chính thống (Oracle Java Documentation hoặc Apache Commons Documentation).
Không tự suy đoán hoặc bịa ra phương thức mới.