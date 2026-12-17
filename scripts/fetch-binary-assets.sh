#!/usr/bin/env bash
# Fetch the binary assets that cannot travel through the UTF-8 snapshot push
# used to publish this repository. The files are unchanged upstream assets,
# pinned to the exact upstream commit this lite build derives from and
# verified by SHA-256. Existing files are left alone after verification.
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
UPSTREAM_COMMIT="a46a4b4234bcae6191232ddb051c2f205463be6d"
BASE_URL="https://raw.githubusercontent.com/Dinesh210805/aura-android-use/${UPSTREAM_COMMIT}"

assets=(
  "aura-android/app/src/main/assets/onboarding/aura_logo_mono.png e28a2e698b8128aa76a55f863cd888edacf6c1a13f98af22e76e388f48c03fba"
  "aura-android/app/src/main/res/drawable-hdpi/ic_notification.png fd50c6ffe50db60b5e32024be8f095c7cbb4d0ccbd4d21310431f015f06fad71"
  "aura-android/app/src/main/res/drawable-mdpi/ic_notification.png 654cfda03a5ea3af10cac8e50a359833dac4e5aa3c777f1837ed149752aef719"
  "aura-android/app/src/main/res/drawable-nodpi/aura_mark.png 9d18fa037c682dc26e0861d3675280825c5499bb09ba6cfbc269a0b6ec50a9c5"
  "aura-android/app/src/main/res/drawable-xhdpi/ic_notification.png a17e2aa03eab213403ac6cf247cb285629a70ee0b2770a9def7b11ee0f022315"
  "aura-android/app/src/main/res/drawable-xxhdpi/ic_notification.png 4ed4f532f01be60288cfe6d16d0081b1771fa310298e504992051bb110083876"
  "aura-android/app/src/main/res/drawable-xxxhdpi/ic_notification.png 484993f18181cf7954cf0e5248705f2fd726b3fec578ae6488d2374845fb730c"
  "aura-android/app/src/main/res/font/instrument_sans.ttf b24f1812584816958afcf22e22d08e44318c5e51651e25d2438efdde389b33b1"
  "aura-android/app/src/main/res/font/instrument_serif.ttf 498efd461f6ddfcb7a111bf9a565709d2085d48201d501ead960d93e84ffbb88"
  "aura-android/app/src/main/res/mipmap-hdpi/ic_launcher.png 4cda206776e87900ee9a3ea2ad44b79e1413f10728601be3dfdaae872ee81c27"
  "aura-android/app/src/main/res/mipmap-hdpi/ic_launcher_background.png 8d27ec0be104d36429657fdbfc80349f2763d9b8aa7d872e470d0406d2028f9c"
  "aura-android/app/src/main/res/mipmap-hdpi/ic_launcher_foreground.png d5c472f04f9149a1ef519150174563005672ba66287324bf166e2ff696601b96"
  "aura-android/app/src/main/res/mipmap-hdpi/ic_launcher_monochrome.png ee51e2e266c8ea580e0974c66a0fe8480e977494352f49b25260a20580269618"
  "aura-android/app/src/main/res/mipmap-hdpi/ic_launcher_round.png 31ccbc4ced3a9cba31cef04073f1671843e1994e000aa4ddc735446337d66eff"
  "aura-android/app/src/main/res/mipmap-mdpi/ic_launcher.png 0f219c06c6d082d6877fb81bb5c9a3bce4b3fd6b8b7b635e3316ebd991601b19"
  "aura-android/app/src/main/res/mipmap-mdpi/ic_launcher_background.png 48361073c481e9257b807ecb353aa6638788faa3613fdc5e75eab16a28dcbbfa"
  "aura-android/app/src/main/res/mipmap-mdpi/ic_launcher_foreground.png 80e4454be82c7cd0b443ca35ffb3b2e164cf791c34457577d734aa9b7f08c075"
  "aura-android/app/src/main/res/mipmap-mdpi/ic_launcher_monochrome.png 9f3b1343a16ba907f15723662376e33d81aa2b0915bbf69fc7857ebc6b8c4f15"
  "aura-android/app/src/main/res/mipmap-mdpi/ic_launcher_round.png 9911ce244f8605e12b94b2ac40cd700a140ad1c483efb201e8f314b2f48f6982"
  "aura-android/app/src/main/res/mipmap-xhdpi/ic_launcher.png bd184d21b88aa8feb4d30436d32c9b731cbc5b7b9508ab127620443cb648dfa5"
  "aura-android/app/src/main/res/mipmap-xhdpi/ic_launcher_background.png dd27197a4d6accb07c0e207ce58f149a176bd3da6b1379d384cb672ca52a55b7"
  "aura-android/app/src/main/res/mipmap-xhdpi/ic_launcher_foreground.png 175f37ebabe55d5846e6a9466c8267e2a223e4205f79cc36793ac3c9a477f9d0"
  "aura-android/app/src/main/res/mipmap-xhdpi/ic_launcher_monochrome.png 5ab40d50f9d046712bb3eb6f08d850955b01dc85fde2eb91de348d4e7aa3d6d0"
  "aura-android/app/src/main/res/mipmap-xhdpi/ic_launcher_round.png 61e58379ba5efb3ef2012ae4f2652bf7a1f436a29380d9a16bd58266c83d06ab"
  "aura-android/app/src/main/res/mipmap-xxhdpi/ic_launcher.png 3230bf84a8f2e52ee99ab9e9808006367eee75ecda8f49b3066f510612e978e1"
  "aura-android/app/src/main/res/mipmap-xxhdpi/ic_launcher_background.png 4615a8a00658644be08bb9057d8e9c684a4fd35c9578a904dfd721dff2ba3207"
  "aura-android/app/src/main/res/mipmap-xxhdpi/ic_launcher_foreground.png 37fb8bc17bad1b714e8215db55cfb6c455db15ad4e969a1eb76392edb5727661"
  "aura-android/app/src/main/res/mipmap-xxhdpi/ic_launcher_monochrome.png ff55643a0c4ef0fcc18d4e9f7d9080b0bded51d1f9fc9dedf125ee0e3454aac8"
  "aura-android/app/src/main/res/mipmap-xxhdpi/ic_launcher_round.png e741d5b7f1fde944ea174d8f0941c6015cb6dd3c4cb709be0090d4548b00eeba"
  "aura-android/app/src/main/res/mipmap-xxxhdpi/ic_launcher.png b05d479509cdcc82b19ff5ac1322269a9dac603a592119fd0de0301673899626"
  "aura-android/app/src/main/res/mipmap-xxxhdpi/ic_launcher_background.png 73a0018255832a13259b9a0559255cccd5e27a61f28c651fda0eeebb1baa13cb"
  "aura-android/app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.png a6588f2089ad73aa3eec2999bcf5397fb03f321acd79b1b680756ae6618eec6a"
  "aura-android/app/src/main/res/mipmap-xxxhdpi/ic_launcher_monochrome.png 8a14d0c22441d40dbf18349025d5ab50b54e66c5177afc9108ff9945e579a6df"
  "aura-android/app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png 42c082ca13f540ecad5e589036d0dcbfb4ef35aecb2ab8f4fe55b4c4c63eb069"
  "aura-android/gradle/wrapper/gradle-wrapper.jar e996d452d2645e70c01c11143ca2d3742734a28da2bf61f25c82bdc288c9e637"
)

for entry in "${assets[@]}"; do
  rel="${entry% *}"
  expected="${entry##* }"
  dest="${ROOT}/${rel}"
  if [[ ! -f "${dest}" ]]; then
    mkdir -p "$(dirname "${dest}")"
    echo "Fetching ${rel}"
    curl --fail --location --silent --show-error "${BASE_URL}/${rel}" --output "${dest}"
  fi
  actual="$(sha256sum "${dest}" | awk '{print $1}')"
  if [[ "${actual}" != "${expected}" ]]; then
    echo "Checksum mismatch for ${rel}: expected ${expected}, got ${actual}" >&2
    exit 1
  fi
done

echo "Binary assets verified (${#assets[@]} files)."
