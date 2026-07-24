<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>OU Tasker - Quản Lý Deadline & Kế Hoạch</title>
  <!-- Bootstrap 5 CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- FontAwesome Icons -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
  
  <style>
    /* TOÀN BỘ MÀU TỦ ĐẠO XANH BIỂN (OCEAN BLUE) */
    :root {
      --ocean-blue-primary: #0f4c81;
      --ocean-blue-dark: #1e3d59;
      --ocean-blue-light: #e8f1f5;
      --ocean-blue-hover: #0b3c67;
    }

    body {
      background-color: var(--ocean-blue-light);
      font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    }

    .app-card { 
      border-radius: 16px; 
      overflow: hidden; 
      border: 2px solid var(--ocean-blue-primary);
    }

    /* Tùy chỉnh Header Xanh Biển */
    .bg-ocean {
      background-color: var(--ocean-blue-primary) !important;
      color: #ffffff;
    }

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

    .text-ocean {
      color: var(--ocean-blue-primary) !important;
    }

    .upload-section { 
      background-color: #f0f7ff; 
      border: 2px dashed #a5c7eb; 
    }

    .progress { 
      height: 12px; 
      border-radius: 6px; 
    }

    .progress-bar {
      background-color: var(--ocean-blue-primary) !important;
    }
  </style>
</head>
<body class="py-4">

  <div class="container d-flex justify-content-center align-items-center style="min-height: 90vh;">
    
    <!-- ================= 1. MÀN HÌNH ĐĂNG NHẬP ================= -->
    <div id="login-screen" class="card app-card shadow-lg w-100" style="max-width: 450px;">
      <div class="card-header bg-ocean text-center py-4">
        <h3 class="m-0 fw-bold"><i class="fa-solid fa-user-lock me-2"></i>OU TASKER</h3>
        <small class="text-white-50">Cổng Quản Lý Deadline Sinh Viên</small>
      </div>
      <div class="card-body p-4">
        <form onsubmit="xuLyDangNhap(event)">
          <div class="mb-3">
            <label for="username" class="form-label fw-bold text-ocean">
              <i class="fa-solid fa-user me-1"></i>Tên đăng nhập / MSSV:
            </label>
            <input type="text" id="username" class="form-control form-control-lg fs-6" placeholder="Nhập tên đăng nhập..." required>
          </div>
          <div class="mb-4">
            <label for="password" class="form-label fw-bold text-ocean">
              <i class="fa-solid fa-key me-1"></i>Mật khẩu:
            </label>
            <input type="password" id="password" class="form-control form-control-lg fs-6" placeholder="Nhập mật khẩu..." required>
          </div>
          <button type="submit" class="btn btn-ocean w-100 btn-lg fs-6 fw-bold shadow-sm">
            <i class="fa-solid fa-right-to-bracket me-2"></i>Đăng Nhập
          </button>
        </form>
      </div>
    </div>

    <!-- ================= 2. MÀN HÌNH ỨNG DỤNG CHÍNH ================= -->
    <div id="app-screen" class="card app-card shadow-lg w-100 d-none" style="max-width: 650px;">
      
      <!-- Header -->
      <div class="card-header bg-ocean py-3 d-flex justify-content-between align-items-center px-4">
        <h4 class="m-0 fw-bold"><i class="fa-solid fa-pen-to-square me-2"></i>OU TASKER</h4>
        <div>
          <span class="me-2 text-white small" id="user-display">Xin chào!</span>
          <button class="btn btn-sm btn-light fw-bold text-danger py-1 px-2" onclick="dangXuat()">
            <i class="fa-solid fa-right-from-bracket me-1"></i>Thoát
          </button>
        </div>
      </div>

      <!-- Body -->
      <div class="card-body p-4">
        
        <!-- KHUNG THÔNG BÁO NHẮC NHỞ KHẨN CẤP -->
        <div id="reminder-box" class="alert alert-warning alert-dismissible fade show d-none" role="alert">
          <i class="fa-solid fa-triangle-exclamation me-2 text-danger"></i>
          <strong>CẢNH BÁO NHẮC NHỞ:</strong> <span id="reminder-msg">Bạn chưa nộp file bài tập lớn!</span>
        </div>

        <h5 class="fw-bold mb-3 text-ocean">
          <i class="fa-solid fa-list-check me-2"></i>Nhiệm vụ cần thực hiện hôm nay:
        </h5>

        <!-- Task Box -->
        <div id="task-box" class="card border-danger shadow-sm mb-4">
          <div class="card-body position-relative">
            <span class="badge bg-danger position-absolute top-0 end-0 m-3">[ID: rose]</span>
            <h6 class="card-title fw-bold text-danger mb-2">
              <i class="fa-solid fa-thumbtack me-1"></i> Hạn chót:
            </h6>
            <p class="card-text mb-3 fs-5 fw-semibold text-dark">
              Nộp file tài liệu bài tập lớn môn Ứng dụng Web!
            </p>

            <!-- Khung nộp file bài tập -->
            <div class="upload-section p-3 rounded">
              <label for="file-input" class="form-label fw-bold text-ocean mb-2">
                <i class="fa-solid fa-file-arrow-up me-1"></i> Tải file bài tập lên:
              </label>
              <div class="input-group">
                <input type="file" class="form-control" id="file-input">
                <button class="btn btn-ocean" type="button" onclick="nopBai()">
                  <i class="fa-solid fa-paper-plane me-1"></i> Nộp bài
                </button>
              </div>
              <div id="file-status" class="form-text mt-2 fw-semibold text-success d-none d-flex justify-content-between align-items-center">
                <span><i class="fa-solid fa-circle-check me-1"></i> Đã nộp file: <span id="file-name"></span></span>
                <button class="btn btn-sm btn-outline-danger py-0" onclick="huyNopBai()"><i class="fa-solid fa-trash me-1"></i>Hủy nộp</button>
              </div>
            </div>

          </div>
        </div>

        <!-- Action Buttons -->
        <div class="row g-2 text-center mb-4">
          <div class="col-4">
            <button class="btn btn-outline-ocean w-100 fw-bold" onclick="hienKeHoach()">
              <i class="fa-solid fa-eye me-1"></i> Show
            </button>
            <small class="d-block text-muted mt-1">(Hiện tất cả)</small>
          </div>
          <div class="col-4">
            <button class="btn btn-outline-success w-100 fw-bold" onclick="anKeHoach()">
              <i class="fa-solid fa-check me-1"></i> Hide
            </button>
            <small class="d-block text-muted mt-1">(Ẩn/Xong)</small>
          </div>
          <div class="col-4">
            <button class="btn btn-outline-danger w-100 fw-bold" onclick="resetToanBo()">
              <i class="fa-solid fa-rotate-left me-1"></i> Reset
            </button>
            <small class="d-block text-muted mt-1">(Xóa toàn bộ)</small>
          </div>
        </div>

        <!-- BẢNG KẾ HOẠCH TRONG TUẦN -->
        <div id="weekly-plan-box" class="card shadow-sm border-0 d-none" style="border-top: 4px solid var(--ocean-blue-primary) !important;">
          <div class="card-header bg-ocean text-white fw-bold d-flex justify-content-between align-items-center">
            <span><i class="fa-solid fa-calendar-week me-2"></i>Bảng Kế Hoạch Trong Tuần</span>
            <small class="badge bg-light text-dark" id="progress-text">0/7 ngày có công việc</small>
          </div>
          <div class="p-2 bg-light">
            <div class="progress">
              <div id="progress-bar" class="progress-bar" role="progressbar" style="width: 0%"></div>
            </div>
          </div>
          <div class="card-body p-0">
            <div class="table-responsive">
              <table class="table table-bordered mb-0 align-middle">
                <thead class="table-light text-center">
                  <tr>
                    <th style="width: 25%;">Thứ / Ngày</th>
                    <th>Nội dung công việc</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td class="fw-bold text-center text-ocean">Thứ 2</td>
                    <td><input type="text" data-day="thu2" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 2..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-ocean">Thứ 3</td>
                    <td><input type="text" data-day="thu3" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 3..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-ocean">Thứ 4</td>
                    <td><input type="text" data-day="thu4" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 4..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-ocean">Thứ 5</td>
                    <td><input type="text" data-day="thu5" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 5..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-ocean">Thứ 6</td>
                    <td><input type="text" data-day="thu6" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 6..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-primary">Thứ 7</td>
                    <td><input type="text" data-day="thu7" class="form-control border-0 plan-item" placeholder="Nhập công việc Thứ 7..." oninput="luuKeHoachData()"></td>
                  </tr>
                  <tr>
                    <td class="fw-bold text-center text-danger">Chủ Nhật</td>
                    <td><input type="text" data-day="cn" class="form-control border-0 plan-item" placeholder="Nhập công việc Chủ Nhật..." oninput="luuKeHoachData()"></td>
                  </tr>
                </tbody>
              </table>
            </div>
          </div>
        </div>

      </div>
    </div>

  </div>

  <script>
    let daNopFile = false;

    // KHI TẢI TRANG: KIỂM TRA TRẠNG THÁI ĐĂNG NHẬP
    window.onload = function() {
      const savedUser = localStorage.getItem('ou_user');
      if (savedUser) {
        hienThiManHinhChinh(savedUser);
      }
    };

    // 1. XỬ LÝ ĐĂNG NHẬP
    function xuLyDangNhap(event) {
      event.preventDefault();
      const userVal = document.getElementById('username').value.trim();
      const passVal = document.getElementById('password').value.trim();

      if (userVal !== "" && passVal !== "") {
        localStorage.setItem('ou_user', userVal);
        hienThiManHinhChinh(userVal);
      }
    }

    function hienThiManHinhChinh(username) {
      document.getElementById('login-screen').classList.add('d-none');
      document.getElementById('app-screen').classList.remove('d-none');
      document.getElementById('user-display').textContent = `Hi, ${username}`;
      khoiTaoDuLieu();
    }

    // 2. XỬ LÝ ĐĂNG XUẤT
    function dangXuat() {
      localStorage.removeItem('ou_user');
      document.getElementById('app-screen').classList.add('d-none');
      document.getElementById('login-screen').classList.remove('d-none');
      document.getElementById('username').value = '';
      document.getElementById('password').value = '';
    }

    // 3. KHỞI TẠO VÀ KHÔI PHỤC DỮ LIỆU KẾ HOẠCH
    function khoiTaoDuLieu() {
      const inputs = document.querySelectorAll('.plan-item');
      inputs.forEach(input => {
        const key = input.getAttribute('data-day');
        const savedValue = localStorage.getItem('ou_tasker_' + key);
        if (savedValue) {
          input.value = savedValue;
        }
      });
      capNhatTienDo();
    }

    function hienKeHoach() {
      document.getElementById('task-box').classList.remove('d-none');
      document.getElementById('weekly-plan-box').classList.remove('d-none');
      kiemTraNhiemVu();
    }

    function anKeHoach() {
      if (!daNopFile) {
        hienNhacNho("Chú ý: Bạn chưa nộp file bài tập mà đã ẩn nhiệm vụ!");
      } else {
        anNhacNho();
      }
      document.getElementById('task-box').classList.add('d-none');
      document.getElementById('weekly-plan-box').classList.add('d-none');
    }

    function nopBai() {
      const fileInput = document.getElementById('file-input');
      const fileStatus = document.getElementById('file-status');
      const fileNameDisplay = document.getElementById('file-name');

      if (fileInput.files.length > 0) {
        daNopFile = true;
        fileNameDisplay.textContent = fileInput.files[0].name;
        fileStatus.classList.remove('d-none');
        anNhacNho();
        alert('Đã nộp thành công: ' + fileInput.files[0].name);
      } else {
        hienNhacNho("Vui lòng chọn 1 file bài tập trước khi nhấn nộp!");
      }
    }

    function huyNopBai() {
      daNopFile = false;
      document.getElementById('file-input').value = '';
      document.getElementById('file-status').classList.add('d-none');
      hienNhacNho("Bạn vừa hủy file nộp! Vui lòng nộp lại bài tập.");
    }

    function resetToanBo() {
      if (confirm("Bạn có chắc chắn muốn xóa toàn bộ kế hoạch và file đã nộp không?")) {
        daNopFile = false;
        document.getElementById('file-input').value = '';
        document.getElementById('file-status').classList.add('d-none');

        const inputs = document.querySelectorAll('.plan-item');
        inputs.forEach(input => {
          input.value = '';
          const key = input.getAttribute('data-day');
          localStorage.removeItem('ou_tasker_' + key);
        });

        capNhatTienDo();

        document.getElementById('task-box').classList.remove('d-none');
        document.getElementById('weekly-plan-box').classList.remove('d-none');
        hienNhacNho("Đã reset ứng dụng! Vui lòng nộp lại bài tập và nhập kế hoạch mới.");
      }
    }

    function luuKeHoachData() {
      const inputs = document.querySelectorAll('.plan-item');
      inputs.forEach(input => {
        const key = input.getAttribute('data-day');
        localStorage.setItem('ou_tasker_' + key, input.value);
      });
      capNhatTienDo();
      kiemTraKeHoach();
    }

    function capNhatTienDo() {
      const inputs = document.querySelectorAll('.plan-item');
      let count = 0;
      inputs.forEach(input => {
        if (input.value.trim() !== '') count++;
      });

      const percent = Math.round((count / 7) * 100);
      document.getElementById('progress-bar').style.width = percent + '%';
      document.getElementById('progress-text').textContent = `${count}/7 ngày có công việc`;
    }

    function kiemTraNhiemVu() {
      if (!daNopFile) {
        hienNhacNho("Nhắc nhở: Nhiệm vụ nộp file bài tập lớn chưa hoàn thành!");
      } else {
        kiemTraKeHoach();
      }
    }

    function kiemTraKeHoach() {
      const inputs = document.querySelectorAll('.plan-item');
      let coKeHoach = false;
      inputs.forEach(input => {
        if (input.value.trim() !== '') coKeHoach = true;
      });

      if (!coKeHoach && daNopFile) {
        hienNhacNho("Bạn chưa điền kế hoạch công việc nào trong tuần này!");
      } else if (daNopFile) {
        anNhacNho();
      }
    }

    function hienNhacNho(noiDung) {
      const reminderBox = document.getElementById('reminder-box');
      const reminderMsg = document.getElementById('reminder-msg');
      reminderMsg.textContent = noiDung;
      reminderBox.classList.remove('d-none');
    }

    function anNhacNho() {
      document.getElementById('reminder-box').classList.add('d-none');
    }
  </script>
</body>
</html>
