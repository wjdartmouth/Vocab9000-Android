# Privacy Policy — Vocab9000 (Android)

**Last updated:** 31 December 2026  
**App:** Vocab9000 (`com.jianwang.vocab9000`)  
**Developer:** Jian Wang  
**Contact:** [GitHub Issues](https://github.com/wjdartmouth/Vocab9000-Android/issues)

**Public URL (for Play Console):** https://wjdartmouth.github.io/Vocab9000-Android/privacy.html

This policy describes how the Android edition of Vocab9000 handles information. The app is designed for on-device learning with minimal data leaving your device. The same text is published as HTML at the public URL above (source: `docs/privacy.html`).

---

## English

### Summary
Vocab9000 does **not** require an account, does **not** show ads, and does **not** track you for advertising or analytics. Learning progress stays on your device. Optional network use is limited to fetching English definitions. Local notifications use data only on your device.

### Information we do **not** collect
- No sign-up, login, or user profile
- No advertising identifiers or third-party ad SDKs
- No analytics / crash-reporting SDKs that send personal data to us
- No sale or sharing of personal data with data brokers

### Information stored **on your device**
Vocab9000 stores learning-related data locally using **Room** (SQLite) and SharedPreferences, including for example:
- Decks and flashcards you create or edit
- Spaced-repetition / progress fields (e.g. learned status, review schedule)
- Cached English definitions after a successful fetch
- Your notification preference, reminder time, TTS language, and UI language preference

This data remains on your device unless you back up or transfer the device with your own system tools (e.g. Google Backup), which is controlled by Google and your account settings—not by Vocab9000 servers (we do not operate an app backend for user data).

### Optional network: Free Dictionary API
English definitions are fetched only after you tap **Show English definition** on a word detail screen or on a flipped study card. The app then requests that English headword from the **Free Dictionary API** (`https://api.dictionaryapi.dev`). Opening a word or flipping a card does not send a network request. If a definition is already cached on the device, it is shown without a new request.  
- Only the word needed for lookup is sent to that service.  
- Successful responses may be **cached on device** so later opens work offline.  
- If the request fails or you are offline, learning still works using bundled glosses (Japanese / Chinese as available).  
We do not control the Free Dictionary API’s own servers or policies; use of that service is optional for the English-definition feature.

### Local notifications
If you enable the daily study reminder in Settings and grant notification permission, Vocab9000 schedules **local** alarms/notifications on your device (default evening time, configurable).  
- Notifications are not sent from our servers.  
- You can turn reminders off in-app or revoke permission in Android Settings.

### Children’s privacy
Vocab9000 is a general vocabulary study app. We do not knowingly collect personal information from children. There is no account system for creating child profiles.

### Your choices
- Disable network: do not tap Show English definition; core study with bundled glosses and IPA still works.  
- Disable notifications: Settings in-app or Android Settings → Apps → Vocab9000.  
- Delete local study data: clear app storage or uninstall the app.

### Changes
We may update this policy when the app’s practices change. The “Last updated” date will be revised; continued use after changes means you accept the updated policy where applicable.

### Contact
Questions about privacy: open an issue at  
https://github.com/wjdartmouth/Vocab9000-Android/issues

---

## 日本語（要約）

Vocab9000（Android）は **アカウント不要・広告なし・トラッキングなし** の単語帳アプリです。

- **端末内:** 学習進捗・デッキ・間隔反復データなどは **Room** 等で端末に保存します。当社のユーザーデータ用サーバーはありません。  
- **任意の通信:** 「英語の定義を表示」をタップしたときだけ **Free Dictionary API** に英単語を問い合わせ、成功時は端末にキャッシュします。単語を開いただけでは通信しません。失敗・オフラインでもバンドル訳と発音記号で学習できます。  
- **通知:** 設定でオンにした場合のみ **ローカル通知**（サーバー配信ではありません）。  
- **連絡先:** https://github.com/wjdartmouth/Vocab9000-Android/issues

詳細は上記 English 本文に準じます。

---

## 简体中文（摘要）

Vocab9000（Android）是一款**无需账号、无广告、无追踪**的单词学习应用。

- **仅保存在设备上:** 学习进度、卡组、间隔重复数据等通过 **Room** 等存储在您的设备上。我们没有用于保存用户数据的服务器。
- **可选网络:** 仅在点按“显示英语释义”后，向 **Free Dictionary API** 发送该英语词，成功后会缓存到本机。只打开单词不会发起请求。请求失败或离线时，仍可使用捆绑的日语/中文释义和音标学习。
- **通知:** 仅在设置中开启时使用**本地通知**（不是服务器推送）。
- **联系方式:** https://github.com/wjdartmouth/Vocab9000-Android/issues

完整说明以英文正文为准。

---

## 繁體中文（摘要）

Vocab9000（Android）是一款**無需帳號、無廣告、無追蹤**的單字學習應用。

- **僅保存在裝置上:** 學習進度、卡組、間隔重複資料等透過 **Room** 等儲存在您的裝置上。我們沒有用於保存使用者資料的伺服器。
- **可選網路:** 僅在點按「顯示英語釋義」後，向 **Free Dictionary API** 傳送該英語詞，成功後會快取到本機。只開啟單字不會發出請求。請求失敗或離線時，仍可使用綁定的日語/中文釋義和音標學習。
- **通知:** 僅在設定中開啟時使用**本地通知**（不是伺服器推播）。
- **聯絡方式:** https://github.com/wjdartmouth/Vocab9000-Android/issues

完整說明以英文正文為準。
