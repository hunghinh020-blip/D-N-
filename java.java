// Biến kiểm tra trạng thái file đã nộp hay chưa
let daNopFile = false;

// ========================================================
// A. QUẢN LÝ ĐĂNG NHẬP & TẢI MÀN HÌNH BAN ĐẦU
// ========================================================

// Kiểm tra phiên đăng nhập cũ khi tải/F5 lại trang
window.onload = function() {
  const savedUser = localStorage.getItem('ou_user');
  if (savedUser) {
    hienThiManHinhChinh(savedUser);
  }
};

// Hàm xử lý sự kiện bấm nút Đăng Nhập
function xuLyDangNhap(event) {
  event.preventDefault(); // Chặn hành vi load lại trang của form
  const userVal = document.getElementById('username').value.trim();
  const passVal = document.getElementById('password').value.trim();

  if (userVal !== "" && passVal !== "") {
    localStorage.setItem('ou_user', userVal); // Lưu tên người dùng vào bộ nhớ
    hienThiManHinhChinh(userVal);
  }
}

// Chuyển từ màn hình Đăng nhập sang màn hình Ứng dụng chính
function hienThiManHinhChinh(username) {
  document.getElementById('login-screen').classList.add('d-none');
  document.getElementById('app-screen').classList.remove('d-none');
  document.getElementById('user-display').textContent = `Hi, ${username}`;
  khoiTaoDuLieu(); // Khôi phục dữ liệu tuần đã lưu
}

// Hàm xử lý nút Đăng xuất
function dangXuat() {
  localStorage.removeItem('ou_user'); // Xóa phiên đăng nhập
  document.getElementById('app-screen').classList.add('d-none');
  document.getElementById('login-screen').classList.remove('d-none');
  document.getElementById('username').value = '';
  document.getElementById('password').value = '';
}


// ========================================================
// B. QUẢN LÝ BÀI TẬP VÀ BẢNG KẾ HOẠCH TUẦN
// ========================================================

// Tải dữ liệu các ngày từ LocalStorage điền vào bảng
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

// Nút Show: Hiện tất cả các bảng
function hienKeHoach() {
  document.getElementById('task-box').classList.remove('d-none');
  document.getElementById('weekly-plan-box').classList.remove('d-none');
  kiemTraNhiemVu();
}

// Nút Hide: Ẩn tất cả các bảng
function anKeHoach() {
  if (!daNopFile) {
    hienNhacNho("Chú ý: Bạn chưa nộp file bài tập mà đã ẩn nhiệm vụ!");
  } else {
    anNhacNho();
  }
  document.getElementById('task-box').classList.add('d-none');
  document.getElementById('weekly-plan-box').classList.add('d-none');
}

// Xử lý nộp file bài tập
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

// Xử lý hủy file nộp
function huyNopBai() {
  daNopFile = false;
  document.getElementById('file-input').value = '';
  document.getElementById('file-status').classList.add('d-none');
  hienNhacNho("Bạn vừa hủy file nộp! Vui lòng nộp lại bài tập.");
}

// Nút Reset: Xóa sạch dữ liệu bài tập + kế hoạch tuần + LocalStorage
function resetToanBo() {
  if (confirm("Bạn có chắc chắn muốn xóa toàn bộ kế hoạch và file đã nộp không?")) {
    // 1. Reset file
    daNopFile = false;
    document.getElementById('file-input').value = '';
    document.getElementById('file-status').classList.add('d-none');

    // 2. Xóa các ô nhập & bộ nhớ trình duyệt
    const inputs = document.querySelectorAll('.plan-item');
    inputs.forEach(input => {
      input.value = '';
      const key = input.getAttribute('data-day');
      localStorage.removeItem('ou_tasker_' + key);
    });

    // 3. Reset thanh tiến độ
    capNhatTienDo();

    // 4. Mở lại các khung và nhắc nhở
    document.getElementById('task-box').classList.remove('d-none');
    document.getElementById('weekly-plan-box').classList.remove('d-none');
    hienNhacNho("Đã reset ứng dụng! Vui lòng nộp lại bài tập và nhập kế hoạch mới.");
  }
}

// Tự động lưu chữ vào LocalStorage ngay khi gõ phím
function luuKeHoachData() {
  const inputs = document.querySelectorAll('.plan-item');
  inputs.forEach(input => {
    const key = input.getAttribute('data-day');
    localStorage.setItem('ou_tasker_' + key, input.value);
  });
  capNhatTienDo();
  kiemTraKeHoach();
}

// Cập nhật % thanh tiến độ theo số ô đã nhập công việc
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

// Kiểm tra nhiệm vụ nộp bài
function kiemTraNhiemVu() {
  if (!daNopFile) {
    hienNhacNho("Nhắc nhở: Nhiệm vụ nộp file bài tập lớn chưa hoàn thành!");
  } else {
    kiemTraKeHoach();
  }
}

// Kiểm tra xem đã điền kế hoạch chưa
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

// Hàm hiện/ẩn khung thông báo nhắc nhở màu vàng
function hienNhacNho(noiDung) {
  const reminderBox = document.getElementById('reminder-box');
  const reminderMsg = document.getElementById('reminder-msg');
  reminderMsg.textContent = noiDung;
  reminderBox.classList.remove('d-none');
}

function anNhacNho() {
  document.getElementById('reminder-box').classList.add('d-none');
}