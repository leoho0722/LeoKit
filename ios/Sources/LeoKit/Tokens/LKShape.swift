//
//  LKShape.swift
//  LeoKit
//
//  Created by Leo Ho on 2026/09/19.
//

import SwiftUI

/// 各級圓角，直接當成背景或外框的形狀使用
///
/// - Note: Apple 平台一律用連續曲線圓角，轉角比正圓弧柔和；數值與 Android 相同但曲線不同
/// - Note: 只要半徑數字不要形狀時改讀 `LKRadius`
public enum LKShape {

    // MARK: - Properties

    /// 不做圓角：滿版圖片、貼齊邊緣的分隔區塊
    public static let none = RoundedRectangle(cornerRadius: LKRadius.radius0, style: .continuous)

    /// checkbox、小標記、內嵌的程式碼片段
    public static let xs = RoundedRectangle(cornerRadius: LKRadius.radius4, style: .continuous)

    /// 小尺寸按鈕、分段控制項裡的選取指示
    public static let sm = RoundedRectangle(cornerRadius: LKRadius.radius6, style: .continuous)

    /// 預設圓角：按鈕、輸入框、小卡片
    public static let md = RoundedRectangle(cornerRadius: LKRadius.radius10, style: .continuous)

    /// 卡片、群組列表容器、彈出選單
    public static let lg = RoundedRectangle(cornerRadius: LKRadius.radius14, style: .continuous)

    /// 漸層或品牌色底的主卡，一個畫面通常只有一張
    public static let hero = RoundedRectangle(cornerRadius: LKRadius.radius16, style: .continuous)

    /// 對話框、大型特色卡片。由下往上推出的面板交給系統的 `.sheet`，不用自己套圓角
    public static let xl = RoundedRectangle(cornerRadius: LKRadius.radius20, style: .continuous)

    /// 行動裝置上最大的圓角
    public static let xxl = RoundedRectangle(cornerRadius: LKRadius.radius28, style: .continuous)
}
