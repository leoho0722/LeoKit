//
//  String+LKInitials.swift
//  LeoKit
//
//  Created by Leo Ho on 2026/12/24.
//

// MARK: - LKInitials

extension String {

    /// 從完整名稱取出頭像要顯示的首字
    ///
    /// - Note: 中日韓取第一個字，其他文字取前兩個詞的首字母大寫；只有空白時是空字串
    var avatarInitials: String {
        let words = split(whereSeparator: \.isWhitespace)
        guard let first = words.first?.first else {
            return ""
        }
        if String(first).contains(/^[\p{Script=Han}\p{Script=Hiragana}\p{Script=Katakana}\p{Script=Hangul}\p{Script=Bopomofo}]/) {
            return String(first)
        }
        return words
            .prefix(2)
            .compactMap { $0.first?.uppercased() }
            .joined()
    }
}
