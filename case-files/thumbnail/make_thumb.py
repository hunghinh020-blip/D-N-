"""Thumbnail kiểu 'câu hỏi bỏ trống' cho The Case Files.
Dùng: python3 make_thumb.py [anh_mat_nghi_pham.jpg] [out.png]
Không có ảnh -> dùng bóng người (silhouette) làm chỗ giữ chỗ."""
import sys, random, os
from PIL import Image, ImageDraw, ImageFont, ImageFilter, ImageOps, ImageEnhance

W, H = 1280, 720
HERE = os.path.dirname(os.path.abspath(__file__))
MARKER = sys.argv[3] if len(sys.argv) > 3 else os.path.join(HERE, "PermanentMarker.ttf")
MONO = "/usr/share/fonts/truetype/dejavu/DejaVuSansMono-Bold.ttf"
RED = (214, 28, 34)
INK = (22, 30, 58)

LINES = [("#1", "= ASLEEP", False), ("#2", "= ASLEEP", False), ("#3", "= ? ? ?", True)]
HEADER = "HER STORY"
STAMP = "03/14/2026  22:47:09"

random.seed(7)
img = Image.new("RGB", (W, H), (12, 12, 14))

# ---------- right: bodycam panel ----------
px0 = 600
pw = W - px0
if len(sys.argv) > 1 and os.path.exists(sys.argv[1]) and sys.argv[1] != "-":
    face = Image.open(sys.argv[1]).convert("RGB")
    face = ImageOps.fit(face, (pw, H), centering=(0.5, 0.35))
else:
    face = Image.new("RGB", (pw, H), (38, 44, 42))
    d = ImageDraw.Draw(face)
    for y in range(H):  # background gradient (night porch light)
        c = int(70 - 45 * y / H)
        d.line([(0, y), (pw, y)], fill=(c, c + 6, c + 2))
    d.ellipse([pw * 0.55, -120, pw * 1.3, 260], fill=(120, 118, 96))  # porch light glow
    face = face.filter(ImageFilter.GaussianBlur(60))
    d = ImageDraw.Draw(face)
    cx = pw // 2 + 30
    d.ellipse([cx - 120, 150, cx + 120, 450], fill=(16, 17, 18))          # head
    d.rectangle([cx - 55, 420, cx + 55, 520], fill=(16, 17, 18))          # neck
    d.ellipse([cx - 330, 470, cx + 330, 980], fill=(16, 17, 18))          # shoulders
    rim = Image.new("L", (pw, H), 0)
    ImageDraw.Draw(rim).ellipse([cx - 124, 146, cx + 116, 446], outline=150, width=6)
    rim = rim.filter(ImageFilter.GaussianBlur(5))
    face.paste((150, 150, 135), (0, 0), rim)
# bodycam look: desaturate, slight green, contrast, scanlines, noise
face = ImageEnhance.Color(face).enhance(0.35)
face = ImageEnhance.Contrast(face).enhance(1.15)
r, g, b = face.split()
face = Image.merge("RGB", (r.point(lambda v: v * 0.92), g, b.point(lambda v: v * 0.9)))
noise = Image.effect_noise((pw, H), 28).convert("RGB")
face = Image.blend(face, noise, 0.07)
sl = ImageDraw.Draw(face)
for y in range(0, H, 3):
    sl.line([(0, y), (pw, y)], fill=(0, 0, 0), width=1)
img.paste(face, (px0, 0))
d = ImageDraw.Draw(img)
mono = ImageFont.truetype(MONO, 26)
d.text((W - 360, H - 62), STAMP, font=mono, fill=(235, 235, 225))
d.text((W - 230, 30), "BODYCAM", font=mono, fill=(235, 235, 225))
d.ellipse([W - 262, 36, W - 244, 54], fill=RED)

# ---------- left: legal-pad note, slightly rotated ----------
nw, nh = 700, 780
note = Image.new("RGBA", (nw, nh), (0, 0, 0, 0))
nd = ImageDraw.Draw(note)
nd.rectangle([0, 0, nw, nh], fill=(244, 236, 200, 255))
for y in range(150, nh, 62):
    nd.line([(0, y), (nw, y)], fill=(150, 180, 210, 255), width=2)
nd.line([(92, 0), (92, nh)], fill=(220, 120, 120, 255), width=3)
paper_noise = Image.effect_noise((nw, nh), 18).convert("L")
note.putalpha(255)
tex = Image.merge("RGBA", [paper_noise] * 3 + [Image.new("L", (nw, nh), 22)])
note = Image.alpha_composite(note, tex)
nd = ImageDraw.Draw(note)
fh = ImageFont.truetype(MARKER, 54)
size = 104
while True:
    fl = ImageFont.truetype(MARKER, size)
    if max(nd.textlength(a + " " + b, font=fl) for a, b, _ in LINES) <= nw - 175: break
    size -= 2
nd.text((118, 60), HEADER, font=fh, fill=INK)
nd.line([(118, 132), (118 + nd.textlength(HEADER, font=fh), 128)], fill=INK, width=5)
y = 175
for lab, rest, red in LINES:
    nd.text((118, y), lab, font=fl, fill=INK)
    x = 118 + nd.textlength(lab + " ", font=fl)
    if red:
        nd.text((x, y), "=", font=fl, fill=INK)
        x2 = x + nd.textlength("= ", font=fl)
        fq = ImageFont.truetype(MARKER, 150)
        for i in range(3):
            nd.text((x2 + i * 92, y - 32), "?", font=fq, fill=RED)
    else:
        nd.text((x, y), rest, font=fl, fill=INK)
    y += 170
note = note.rotate(2.2, resample=Image.BICUBIC, expand=True)
shadow = Image.new("RGBA", note.size, (0, 0, 0, 0))
shadow.putalpha(note.getchannel("A").point(lambda a: 170 if a else 0))
shadow = shadow.filter(ImageFilter.GaussianBlur(18))
img = img.convert("RGBA")
img.alpha_composite(shadow, (-34, -14))
img.alpha_composite(note, (-48, -36))
img = img.convert("RGB")

# vignette
vg = Image.new("L", (W, H), 0)
ImageDraw.Draw(vg).ellipse([-200, -160, W + 200, H + 160], fill=255)
vg = vg.filter(ImageFilter.GaussianBlur(120))
img = Image.composite(img, Image.new("RGB", (W, H), (0, 0, 0)), vg.point(lambda v: 110 + v * 145 // 255))

out = sys.argv[2] if len(sys.argv) > 2 else os.path.join(HERE, "thumb_i_went_to_sleep.png")
img.save(out)
print(out)
