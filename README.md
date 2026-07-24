/* ========================================================
   1. THƯ VIỆN CSS BÊN NGOÀI (Khai báo trong thẻ <head>)
   ======================================================== */
@import url("https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css");
@import url("https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css");


/* ========================================================
   2. KHAI BÁO BIẾN MÀU & TÙY CHỈNH (CUSTOM CSS)
   ======================================================== */
:root {
  --ocean-blue-primary: #0f4c81; /* Màu xanh biển chủ đạo */
  --ocean-blue-dark: #1e3d59;    /* Màu xanh đậm */
  --ocean-blue-light: #e8f1f5;   /* Màu nền xanh nhạt dịu mắt */
  --ocean-blue-hover: #0b3c67;   /* Màu xanh khi di chuột vào nút */
}

/* Định dạng nền toàn trang */
body {
  background-color: var(--ocean-blue-light);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

/* Bo tròn góc cho khung ứng dụng */
.app-card { 
  border-radius: 16px; 
  overflow: hidden; 
  border: 2px solid var(--ocean-blue-primary);
}

/* Các lớp màu nền và chữ xanh biển */
.bg-ocean {
  background-color: var(--ocean-blue-primary) !important;
  color: #ffffff;
}

.text-ocean {
  color: var(--ocean-blue-primary) !important;
}

/* Kiểu dáng nút bấm Xanh biển */
.btn-ocean {
  background-color: var(--ocean-blue-primary);
  color: #ffffff;
  transition: all 0.3s ease;
}

.btn-ocean:hover {
  background-color: var(--ocean-blue-hover);
  color: #ffffff;
}

.btn-outline-ocean {
  color: var(--ocean-blue-primary);
  border-color: var(--ocean-blue-primary);
}

.btn-outline-ocean:hover {
  background-color: var(--ocean-blue-primary);
  color: #ffffff;
}

/* Khung tải file bài tập (Nền xanh rất nhạt, viền nét đứt) */
.upload-section { 
  background-color: #f0f7ff; 
  border: 2px dashed #a5c7eb; 
}

/* Thanh tiến độ công việc */
.progress { 
  height: 12px; 
  border-radius: 6px; 
}

.progress-bar {
  background-color: var(--ocean-blue-primary) !important;
}
