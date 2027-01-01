//
//  LKRadius.generated.swift
//  LeoKit
//
//  Created by Leo Ho on 2026/09/19.
//

// LeoKit — 由 tokens/generate.mjs 產生，請勿手動編輯。
// 來源：tokens/tokens.json；要改 token 請改那裡，然後執行 `node tokens/generate.mjs`。

import Foundation

/// 圓角半徑的刻度，名稱就是實際的 pt 數
///
/// - Note: `radiusPill` 是例外，代表兩端全圓
/// - Note: iOS 請透過 `LKShape` 取用，它已經套上 Apple 平台該用的連續曲線圓角
public enum LKRadius {

    // MARK: - Properties

    /// 滿版元素：全寬圖片、貼齊邊緣的分隔區塊
    public static let radius0: CGFloat = 0

    /// checkbox、小 badge、內嵌 code
    public static let radius4: CGFloat = 4

    /// 小尺寸按鈕（control-h-sm）、segmented control 內的選取指示、toast 內的動作
    ///
    /// - Note: filter chip 用 radius-pill
    public static let radius6: CGFloat = 6

    /// 預設半徑：按鈕、輸入框、小卡片
    public static let radius10: CGFloat = 10

    /// 卡片、群組化列表容器、彈出選單
    public static let radius14: CGFloat = 14

    /// 漸層或品牌色底的主卡，一個畫面通常只有一張
    public static let radius16: CGFloat = 16

    /// bottom sheet 與 dialog 的上緣、大型特色卡片
    public static let radius20: CGFloat = 20

    /// 全螢幕 sheet 上緣、行動端最大圓角
    public static let radius28: CGFloat = 28

    /// 膠囊按鈕、filter chip、狀態 badge、avatar
    ///
    /// - Note: Android FAB 請用 radius-14 而非 pill
    public static let radiusPill: CGFloat = 999
}
