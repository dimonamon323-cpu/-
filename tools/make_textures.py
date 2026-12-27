#!/usr/bin/env python3
"""Generate 16x16 Minecraft textures for Healing Herb mod."""
from PIL import Image, ImageDraw
import os

OUT = "healing-herb-mod"
os.makedirs(f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/item", exist_ok=True)
os.makedirs(f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/block", exist_ok=True)
os.makedirs(f"{OUT}/resourcepack/HealingHerb-ResourcePack/assets/minecraft/textures/item", exist_ok=True)
os.makedirs(f"{OUT}/preview", exist_ok=True)

def save(img, *paths):
    for p in paths:
        img.save(p)
        print("saved", p)

# ---------- healing_herb item: leaf + purple buds ----------
img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
d = ImageDraw.Draw(img)
# stem
d.line([(8, 15), (8, 8)], fill=(60, 120, 40, 255), width=1)
# leaves (green)
d.ellipse([2, 6, 9, 11], fill=(46, 160, 60, 255))
d.ellipse([7, 6, 14, 11], fill=(58, 180, 70, 255))
d.ellipse([4, 3, 12, 8], fill=(70, 200, 80, 255))
# buds (purple/pink psychedelic)
d.ellipse([5, 1, 8, 4], fill=(170, 60, 200, 255))
d.ellipse([8, 0, 11, 3], fill=(230, 80, 180, 255))
d.ellipse([6, 2, 10, 5], fill=(120, 40, 160, 255))
# sparkle dots
for x, y, c in [(3,2,(255,255,150,255)), (12,4,(150,255,255,255)), (2,9,(255,150,255,255)), (13,9,(255,255,150,255))]:
    d.point((x, y), fill=c)
save(img,
     f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/item/healing_herb.png",
     f"{OUT}/resourcepack/HealingHerb-ResourcePack/assets/minecraft/textures/item/healing_herb.png")

# ---------- healing_seeds item ----------
img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
d = ImageDraw.Draw(img)
# seeds (brown ovals)
d.ellipse([3, 8, 7, 13], fill=(120, 85, 40, 255))
d.ellipse([8, 9, 12, 14], fill=(140, 100, 50, 255))
d.ellipse([6, 6, 10, 10], fill=(100, 70, 30, 255))
# sprout
d.line([(8, 8), (8, 4)], fill=(60, 160, 60, 255), width=1)
d.ellipse([5, 1, 8, 4], fill=(70, 200, 80, 255))
d.ellipse([8, 1, 11, 4], fill=(90, 220, 100, 255))
save(img,
     f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/item/healing_seeds.png",
     f"{OUT}/resourcepack/HealingHerb-ResourcePack/assets/minecraft/textures/item/healing_seeds.png")

# ---------- plant stages ----------
for stage in range(4):
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    # stem grows with stage
    h = 4 + stage * 3
    d.line([(8, 16), (8, 16 - h)], fill=(50, 130, 45, 255), width=1)
    # leaves
    if stage >= 1:
        d.ellipse([3, 16 - h + 2, 8, 16 - h + 5], fill=(46, 160, 60, 255))
        d.ellipse([8, 16 - h + 2, 13, 16 - h + 5], fill=(58, 180, 70, 255))
    if stage >= 2:
        d.ellipse([4, 16 - h - 1, 12, 16 - h + 3], fill=(70, 200, 80, 255))
    if stage >= 3:
        # flowers
        d.ellipse([5, 1, 8, 4], fill=(170, 60, 200, 255))
        d.ellipse([8, 0, 11, 3], fill=(230, 80, 180, 255))
        d.ellipse([6, 2, 10, 5], fill=(120, 40, 160, 255))
        for x, y in [(3, 3), (12, 2), (4, 6)]:
            d.point((x, y), fill=(255, 255, 150, 255))
    save(img, f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/block/healing_plant_stage{stage}.png")

# ---------- preview image (item x8 on dark bg) ----------
prev = Image.new("RGBA", (256, 256), (30, 30, 40, 255))
herb = Image.open(f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/item/healing_herb.png").resize((128, 128), Image.NEAREST)
seeds = Image.open(f"{OUT}/fabric-mod/src/main/resources/assets/healingherb/textures/item/healing_seeds.png").resize((128, 128), Image.NEAREST)
prev.alpha_composite(herb, (20, 20))
prev.alpha_composite(seeds, (108, 108))
prev.save(f"{OUT}/preview/preview.png")
print("saved preview")
