---
name: "the-case-files-true-crime"
description: "Làm trọn video true crime kênh The Case Files: tìm vụ án mới hot có bodycam/911, viết kịch bản, làm giọng am_michael, tải tư liệu, dựng video có hiệu ứng động và đưa vào CapCut. Bắt buộc kiểm tra quy tắc kiếm tiền YouTube (tiêu đề, thumbnail, kịch bản, hình) trước khi xuất."
---

# The Case Files — video true crime trọn gói

Kênh YouTube tiếng Anh, phong cách phim tài liệu vụ án (kiểu "Black & White Files"). Trả lời người dùng bằng **tiếng Việt**; mọi thứ trong video bằng **tiếng Anh**. Người dùng chỉ cần nói kiểu "làm video vụ án" / "vụ mới body cam" là tự làm hết từ đầu đến khi video nằm trong CapCut, không hỏi lại từng bước. Chỉ dừng hỏi khi thật sự cần (ví dụ dự án/timeline CapCut nào nếu người dùng chưa nói).

> **BẮT BUỘC — KIẾM TIỀN:** mọi video phải qua **mục 10 (Kiểm tra kiếm tiền)**. Áp dụng khi viết kịch bản (mục 2), dựng (mục 7) và viết gói đăng (mục 9). Trước khi xuất FINAL phải chạy đủ checklist mục 10 và báo kết quả cho người dùng. AI YouTube Studio đã nêu kênh dính từ ngữ bạo lực/súng/ma túy/tự tử trong tiêu đề → video bị hạn chế quảng cáo.

Thư mục trên máy người dùng: `D:\TOI PHAM\<tên vụ>` (tải về, kịch bản, giọng, FINAL). Bộ script dựng sẵn ở `D:\TOI PHAM\_TOOLS` (tts.py, gfx.py, gfx2.py, anim.py, align.py, vtt.py, build.py, plan_example.py, audio.py, final.py, beats_example.txt, 2 file .bat mẫu). Đầu mỗi lần làm: `device_stage_files` các file trong `_TOOLS` rồi copy vào `/home/claude/scripts/` (sửa đường dẫn S/tên vụ trong plan.py, build.py cho vụ mới).

## 1. Chọn vụ án (bắt buộc MỚI + HOT)
- Chỉ chọn vụ có diễn biến trong 1–2 tháng gần nhất (vừa tuyên án, kết án, mới công bố bodycam/thẩm vấn, đang xử). Vụ đã xử xong lâu (vd Kouri Richins tháng 5) là KHÔNG hay — người dùng đã chê.
- Phải có tư liệu thật: bodycam, cuộc gọi 911, thẩm vấn, cảnh phòng xử án. Ưu tiên có twist bằng chứng (hiện trường dàn dựng, tin nhắn…).
- WebSearch extended với ngày hiện tại ("bodycam released", "sentenced", "verdict" + tháng/năm), rồi WebFetch bài gốc (CNN, CBS 48 Hours, NewsNation, WHIO, Court TV, EastIdahoNews…) để lấy ngày, tên, con số. Chỉ ghi điều đã đọc được ở nguồn.

## 2. Kịch bản (tiếng Anh, ~2.100–2.500 từ, video 14–18 phút)
- File `beats.txt` dạng beat: `## 01 | [ghi chú hình] [RED: WORD]` rồi các câu đọc (xem beats_example.txt). Số viết bằng chữ ("twenty twenty-six", "nine one one").
- Cấu trúc giữ chân: mở màn hình đen + câu thật trong 911 → hook ("one small detail… would destroy his entire story") → title → bối cảnh gia đình → bí mật/động cơ → đêm xảy ra → 911 thật → bodycam ("watch his face") → hiện trường/bằng chứng → bắt giữ → phiên tòa → tuyên án → thư/lời nạn nhân → kết bằng tên + tuổi nạn nhân. Cứ 1–2 phút có câu cài nút ("Hold on to that story…").
- Chi tiết bị bào chữa phản bác → ghi "prosecutors said". Ghi rõ bị cáo kháng cáo nếu có.
- Trẻ vị thành niên (con nạn nhân…): KHÔNG nêu tên, KHÔNG lộ mặt.
- KHÔNG có đoạn kêu gọi subscribe/màn hình đăng ký ở cuối (người dùng chê xấu). Kết ở câu về nạn nhân rồi fade đen.
- Lưu thêm bản đọc được `KB_<vụ>.txt`.
- **Ad-friendly (xem mục 10):** trong 30s đầu có câu bối cảnh tư liệu (vd *"This is a documentary look at public court records, police bodycam and news reports."*). Kể theo trục điều tra → lời khai → bằng chứng → tòa. KHÔNG tả cách gây chết (số phát đạn, vị trí vết thương, máu), KHÔNG tả cách tự tử, KHÔNG nói cách mua/dùng/liều ma túy. Dùng "he died from his injuries", "the medical examiner ruled…", "toxicology showed…". Tự tử chỉ nhắc như lời nghi phạm khai ("she claimed he took his own life").

## 3. Giọng đọc
Kokoro v1.0, giọng **am_michael**, speed 1.0 (`tts.py`, đọc beats.txt → `out/beat_XX.wav`, FULL_VOICE.wav, TIMING.txt). Sandbox chặn pip/HF nhưng tải được GitHub: `kokoro-v1.0.onnx`, `voices-v1.0.bin` từ github.com/thewh1teagle/kokoro-onnx/releases/download/model-files-v1.0/; espeak-ng từ `piper_linux_x86_64.tar.gz` (rhasspy/piper 2023.11.14-2); vocab từ `git clone --depth 1 https://github.com/thewh1teagle/kokoro-onnx` (src/kokoro_onnx/config.json). onnxruntime có sẵn. Beat chỉ có "." = 2,5s im lặng (loudnorm ra NaN → nan_to_num).

## 4. Tìm link tư liệu
- Sandbox bị chặn YouTube. Dùng built-in browser: `preview_start` youtube.com/results?search_query=… (xin request_access), rồi trên tab đó chạy JS `fetch('/results?search_query='+q)` và regex `"videoRenderer":{"videoId"` để lấy tiêu đề/độ dài/link cho nhiều truy vấn trong 1 lần (navigate mới bị hỏi quyền lại, fetch thì không).
- Cần: bodycam RAW (ưu tiên bản cảnh sát công bố), 911, thẩm vấn, mở màn phiên tòa, lời khai chính, tuyên án (feed gốc không logo), kết án/thư, clip TV cũ của bị cáo nếu có. Ghi `links.txt` dạng `thu_muc | ten_file | url`.

## 5. Tải về máy người dùng — MỘT file .bat duy nhất
Không có device_bash; người dùng chỉ cần nhấp đúp 1 lần. Tạo `TAI_TU_LIEU.bat` (CRLF) gộp cả 4 việc (rút kinh nghiệm: lần đầu tải 360p và phải chạy 2 file):
1. Tải yt-dlp.exe (github.com/yt-dlp/yt-dlp/releases/latest/download/yt-dlp.exe) và ffmpeg (github.com/BtbN/FFmpeg-Builds/releases/download/latest/ffmpeg-master-latest-win64-gpl.zip, Expand-Archive, `set PATH=%~dp0ffmpeg\bin;%PATH%`).
2. Tải video **720p**: `yt-dlp -f "bv*[height<=720]+ba/b[height<=720]" --merge-output-format mp4 -o "<thu_muc>\<ten>.%(ext)s" URL`.
3. Phụ đề: `--skip-download --write-auto-subs --sub-langs "en.*,en" --sub-format vtt --sleep-subtitles 5 -o "SUBS\<ten>"` (không sleep sẽ bị HTTP 429).
4. Cắt đoạn để kéo về: `ffmpeg -n -i X -c copy -map 0 -f segment -segment_time 180 -reset_timestamps 1 SEG\<thu_muc>\<ten>_%03d.mp4`.
Commit .bat vào thư mục vụ, nhắn người dùng nhấp đúp; theo dõi tiến độ bằng device_list_dir.

## 6. Kéo tư liệu về sandbox
- `device_stage_files` mỗi lần gọi chỉ ~60s: file lớn (>40MB) bị timeout → chỉ kéo các đoạn SEG cần (~8–15MB), 3–5 file/lần.
- Phụ đề → transcript: `vtt.py`. Tìm câu quan trọng bằng grep.
- Đoạn segment k bắt đầu ở keyframe ≥ k·180s; lấy offset chính xác bằng `align.py <seg> <vtt> <đoán>` (tương quan sóng âm với mốc từ của phụ đề).
- Xem nội dung bằng contact sheet (`fps=1/6,tile=6x5`) trước khi chọn cảnh.

## 7. Dựng (plan.py + build.py + gfx2/anim)
- `plan.py`: SRC (đường dẫn, crop bỏ logo/lower-third, nhãn góc), BEATS (mỗi beat 1–5 shot: `g('gXX')` card động hoặc `f('SRC',giây)` tư liệu, kèm chữ đỏ R('...') và thời điểm), INSERTS (đoạn tiếng thật chèn sau beat: 911 với sóng âm động, bodycam "Is she gone?"… có phụ đề vàng theo mốc).
- Thời lượng mỗi beat = độ dài giọng đọc; beat dài chia 2–5 shot cho hình đổi liên tục.
- **Card đồ họa phải ĐỘNG** (gfx2.py tạo lớp, anim.py render): chữ trượt lên từng dòng, số chạy (0→141), bong bóng tin nhắn hiện lần lượt, danh sách hiện từng mục, lịch rơi xuống, sơ đồ hiện từng ô + mũi tên, dấu đỏ đóng mạnh, lá thư hiện từng dòng. Cảnh 911/ghi âm: sóng âm `showwaves ... colors=#E0262C@1:draw=full` chạy theo tiếng thật.
- **KHÔNG** dùng zoom/pan bằng crop nguyên pixel trên ảnh tĩnh (gây rung). Ảnh tĩnh: Ken Burns mượt (phóng 4K rồi crop rồi thu về 1080p) hoặc để đứng yên cho lớp chữ chuyển động.
- Chữ đỏ to (Inter Black, đỏ #D61C22, viền tối) bật phóng to rồi thu lại, ~2,8s, nhiều ở các điểm nhấn (INTRUDER?, STAGED, GUILTY…). **Không** dùng chữ đỏ KILLER / MURDER / SHOT / GUN / FENTANYL / SUICIDE — dùng LIE, STAGED, CAUGHT, ARRESTED, GUILTY, EVIDENCE, ONE DETAIL.
- **Hình phản cảm:** cắt hoặc blur mạnh thi thể, máu, vết thương, ảnh hiện trường, vũ khí cận cảnh, ma túy/kim tiêm. Bodycam có cảnh nạn nhân → cắt trước khi thấy. Tiếng 911: bỏ đoạn la hét/tả vết thương. Bleep chửi thề (nhất là 30s đầu).
- Tư liệu: giữ khung tự nhiên (không zoom quá), nền mờ cho clip dọc, nhãn nguồn góc trái 4s (ẩn khi có phụ đề). Ưu tiên bodycam/feed tòa gốc; crop bỏ logo Court TV/NewsNation khi được.
- Âm thanh (`audio.py`): giọng loudnorm -16, tiếng thật -17, whoosh khi chuyển beat, boom khi chữ đỏ; không nhạc nền; tổng loudnorm -14. `final.py`: concat, vignette + grain nhẹ, fade out 1,5s cuối.
- Render `python3 build.py render` (2 worker, ~30–40 phút) chạy nền. Bắt buộc xem lưới khung hình toàn video trước khi xuất: không lộ mặt trẻ em (ảnh gia đình trong bản tin hay trượt sang ảnh có trẻ → dùng ảnh tĩnh đã cắt), chữ không đè nhau.

## 8. Xuất + CapCut
- Chia file cuối `-f segment -segment_time 95 -c copy`; phần nào >~25MB chia đôi tiếp (commit báo HTTP 400 với file ~27–30MB). `device_commit_files` 3–4 file/lần vào `D:\TOI PHAM\<vụ>\FINAL\` kèm `YOUTUBE_<vụ>.txt`.
- CapCut bằng computer use: resolve_access `CapCut` + exe theo phiên bản `...\appdata\local\capcut\apps\<ver>\capcut.exe`; thêm `File Explorer` (click-only) để bấm biểu tượng CapCut trên taskbar. Mở đúng dự án/timeline người dùng nói (lần này: dự án **1030 → Timeline 02**; mặc định dự án "toipham"). Import → gõ đường dẫn thư mục vào ô File name, Enter → bấm 1 file → **Ctrl+A** → Open (đừng gõ danh sách tên file: quá 260 ký tự sẽ lỗi). Kéo nhóm đã chọn xuống timeline, kiểm tra tổng thời lượng khớp. Nếu người dùng đang dùng máy (cửa sổ nhảy lung tung) thì dừng và để họ tự bấm. release_lock khi xong.

## 9. Gói đăng YouTube
`YOUTUBE_<vụ>.txt`: 3 tiêu đề kiểu xung đột/câu hỏi, mô tả (hook bằng câu 911, tóm tắt, CHAPTERS lấy từ timeline.json, SOURCES, ghi bị cáo kháng cáo), tags, gợi ý thumbnail (mặt bị cáo trong bodycam + chữ đỏ rất to).
- **Tiêu đề theo công thức an toàn:** [Nhân vật theo vai] + [lời nói dối/hành vi] + [bằng chứng / cảnh sát đã biết]. Mẫu YouTube khen an toàn: "Jealous Ex Has No Idea Her Getaway Driver Already Told Police Everything", "She Said Her Friend Left in an Uber. Her Own Phone Said Otherwise", "Daughter-in-Law Doesn't Realize Detectives Already Know He Died on Christmas". Mọi từ phải qua bảng mục 10.
- Câu 911 dùng làm hook trong mô tả phải không có từ bạo lực/súng. Tags tránh murder, killer, shot, gun, fentanyl, suicide; dùng true crime documentary, bodycam, police interrogation, investigation, court case, trial, sentencing, detectives.
- Thumbnail: không súng/dao/máu/thi thể/túi xác/ma túy, chữ trên thumbnail chỉ dùng từ an toàn (LIAR?, STAGED, HER STORY, 3 VERSIONS, CAUGHT, GUILTY, THE TEXT, ONE DETAIL). Không lộ mặt trẻ em.
- Nếu vụ có tự tử là chi tiết chính: thêm dòng cuối mô tả "If you or someone you know is struggling, call or text 988 (US Suicide & Crisis Lifeline)."
- Nhắc người dùng: khi đăng, tự xác nhận mức độ phù hợp với nhà quảng cáo **trung thực**; nếu bị vàng nhầm → Yêu cầu xét duyệt thủ công.

## 10. Kiểm tra kiếm tiền (BẮT BUỘC trước khi xuất)
Nguồn: nhận xét AI YouTube Studio về kênh (12/2026) + Nguyên tắc nội dung phù hợp với nhà quảng cáo. True crime VẪN kiếm tiền được khi có bối cảnh tư liệu/tin tức và không có hình phản cảm; YouTube xét cả tiêu đề + thumbnail + mô tả + nội dung, nên sửa tiêu đề không cứu được video có hình máu me.

**Video cũ đã bị nêu (đừng lặp lại):** "…Woman Who Bought the Fentanyl" (ma túy), "…Before the $125 Hitman", "…Boyfriend Is Shot in the Back", "…Husband Shot Himself — …the Gun Was in the Wrong Hand" (súng + tự tử), "Calm Killer Doesn't Realize…".

**Bảng từ — cấm trong tiêu đề, thumbnail, chữ đỏ, tags → dùng thay:**
| Cấm | Thay bằng |
|---|---|
| Killer, Murderer | Suspect, Husband/Wife/Boyfriend/Son (vai thật), Defendant |
| Murder, Killed, Killing | Case, Death Investigation, "The Night He Died", "What Happened to…" |
| Shot, Shooting, Shot Himself | "Died", "Was Found", "One Detail" |
| Gun, Rifle, Pistol, Weapon, Knife | "The Evidence", "The Wrong Hand", "What Police Found" |
| Hitman, Hired Killer | "The $125 Deal", "The Man She Hired", "The Plan" |
| Fentanyl, Drugs, Overdose, Heroin, Meth | "Toxicology Report", "What Was in His System", "The Woman Detectives Were Looking For" |
| Suicide, Killed Himself | "Says He Did It Himself", "Her Version of That Night" |
| Blood, Bloody, Gruesome, Brutal, Stabbed, Dismembered, Massacre | Bỏ hẳn |

Quét tự động trước khi xuất (sửa tới khi không còn dòng nào):
```bash
grep -niwE "kill(ed|er|ing)?|murder(ed|er)?|shot|shoot(ing)?|guns?|rifle|pistol|weapons?|knife|stabbed|hitman|fentanyl|drugs?|overdose|heroin|meth|suicide|blood(y)?|gruesome|brutal|dismembered|massacre" YOUTUBE_<vụ>.txt
grep -noE "R\('[^']*'\)" plan.py | grep -iE "kill|murder|shot|gun|fentanyl|suicide|blood"
```
(Kịch bản đọc được phép nói "shot"/"gun" khi thật cần để kể bằng chứng, nhưng không tả chi tiết vết thương; tiêu đề/thumbnail/chữ đỏ/tags thì tuyệt đối không.)

**Checklist — báo từng mục ✅/❌ cho người dùng trước khi đưa vào CapCut:**
- [ ] 3 tiêu đề không chứa từ cấm, theo công thức an toàn
- [ ] Gợi ý thumbnail: không vũ khí/máu/thi thể/ma túy, chữ an toàn, không mặt trẻ em
- [ ] 30s đầu: có câu bối cảnh tư liệu, không chửi thề, không hình phản cảm
- [ ] Kịch bản không tả chi tiết cách chết / tự tử / dùng ma túy
- [ ] Lưới khung hình: không thi thể, máu, vết thương, hiện trường, vũ khí cận cảnh, mặt trẻ em (đã cắt/blur)
- [ ] Chữ đỏ trong video không dùng từ cấm
- [ ] Mô tả + tags sạch (grep ở trên không ra dòng nào)

## Báo cáo
Cập nhật ngắn bằng tiếng Việt ở mốc lớn. Cuối cùng nói rõ: video nằm ở đâu/timeline nào, thời lượng, kết quả checklist kiếm tiền mục 10, những gì chưa tự kiểm tra được (vd chưa nghe hết tiếng thật, phụ đề có thể lệch ~0,5s, logo còn sót, chất lượng nguồn).