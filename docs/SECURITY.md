# 安全原則

LeoKit 是畫面元件庫，不處理登入、金鑰或使用者帳號，也沒有自己的後端。要保護的是兩件事：網頁元件不把 App 傳入的文字當成 HTML 解析，也不讓傳入的網址執行程式，以及發佈出去的套件確實來自這個 repo。改到這兩件事時先看這裡。

repo 是公開的，這裡只寫原則，以及其他公開檔案已經看得到的事。

## 發現新的弱點時

還沒公開的弱點，不要把細節寫進 repo、commit、issue 或 PR：

- **開發者與 AI 工具**：先私下告訴 repo 擁有者。
- **外部回報者**：開一則 issue，只寫「想回報安全問題」，不附細節，由擁有者提供私下聯絡的方式。

## 網頁元件收到的內容

- **文字永遠是文字。** 標題、說明、儲存格這類字串一律以 `textContent` 或文字節點寫入，裡面的 HTML 標籤只會照原樣顯示。新元件沿用 [`web/src/dom.ts`](../web/src/dom.ts) 的 `h()`，不使用 `innerHTML` 這類會解析 HTML 的寫法。
- **不提供收 HTML 字串的參數。** 需要自訂內容時收 DOM 節點；節點原樣放進畫面，內容由建立它的 App 負責。
- **危險的網址由元件擋下，可不可信由 App 判斷。** 元件收到網址時，要擋下 `javascript:` 這類會執行程式的 scheme，並以瀏覽器解析後的結果判斷，不只比對字串開頭；網址指向哪裡、內容能不能信任，由 App 在傳入前確認。依據：repo 擁有者 2027-01-02 決定。
- **圖示只用內建字形的名稱**，不收 SVG 字串。
- **瀏覽器只存提示的狀態。** `localStorage` 裡只有提示的識別碼、顯示次數與是否關閉，沒有 App 的資料。

## 相依套件

- **發佈的套件盡量不帶相依。** iOS 與 Web 沒有執行時的第三方相依，Android 只有 Compose 與 AndroidX。能由 App 選擇的相依不放進套件，見 [PRODUCT.md](PRODUCT.md#刻意不做)。
- **Token 產生器只用 Node.js 內建模組**，不安裝任何套件就能執行。
- **套件相依的版本寫進 repo。** Web 依 `package-lock.json` 以 `npm ci` 安裝，Android 的版本集中在 [`libs.versions.toml`](../android/gradle/libs.versions.toml)。

## 發佈

- **推 `vX.Y.Z` tag 就等於發佈**，之後沒有人再確認；手動觸發時也要選版本 tag。合併到 `main` 不會發佈。步驟見 [README 的「發佈」](../README.md#發佈)。Maven Central 上的版本不能覆蓋也不能刪除，發錯只能再出一版。
- **推 tag 前先確認版本都改好了。** Web 與 Android 的 job 各自比對 tag 與套件版本，不符時只停下自己那一個，不會擋住其他平台。
- **Maven Central 與簽章的憑證只放在 GitHub Actions secrets**，只傳給執行發佈的那個 step，不提交進 repo。檢查 PR 的 [`ci.yml`](../.github/workflows/ci.yml) 不使用任何發佈憑證。
- **改 [`publish.yml`](../.github/workflows/publish.yml) 會改到發佈權限**，審查時要看觸發條件、權限與憑證傳給誰。
- **安裝用的 token 留在個人設定。** 從 GitHub Packages 安裝 Web 套件的 token 放在 `~/.npmrc`，不寫進專案的 `.npmrc`。

## 已接受的風險

目前沒有。新增項目要先經 repo 擁有者明確同意，並附上日期與依據；不可以只因為文件提過就自行加入。

## 什麼時候更新

元件開始收 HTML、送出資料、儲存新的資料，改變網址的處理方式，新增執行時的相依，或改變發佈的觸發方式與權限時，同一個 PR 更新這份文件。
