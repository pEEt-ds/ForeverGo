#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
dest=app/src/main/assets/bundled_components/radv-xclipse.zip
mkdir -p "$(dirname "$dest")"
tmp=$(mktemp)
trap 'rm -f "$tmp"' EXIT
curl -fL --retry 3 -o "$tmp" 'https://github.com/JimVulkan/radv-xclipse/releases/download/v1.9.5/radv-xclipse-27.0.0-devel-1fb017b.zip'
echo "fb3e499f9f15ace690423a983f07cb40d7288384895f64a286ba75aed141f216  $tmp" | sha256sum -c -
python3 - "$tmp" "$dest" <<'PY'
import json, sys, zipfile
with zipfile.ZipFile(sys.argv[1]) as src, zipfile.ZipFile(sys.argv[2], 'w', compression=zipfile.ZIP_DEFLATED) as dst:
    meta=json.loads(src.read('meta.json'))
    assert meta['libraryName']=='vulkan.radeon.so'
    meta['name']='RADV-Xclipse'
    lib=src.read('vulkan.radeon.so')
    assert lib[:4]==b'\x7fELF' and lib[4]==2 and lib[18:20]==b'\xb7\x00'
    dst.writestr('meta.json',json.dumps(meta,indent=2))
    dst.writestr('vulkan.radeon.so',lib)
    dst.writestr('NOTICE.txt',src.read('NOTICE.txt'))
PY
