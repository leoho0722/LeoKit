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
    /// - Note: 阿拉伯文也只取一個字，兩個字母相鄰會連寫成另一個詞
    /// - Note: 喬治亞文的大寫只用於整段文字，首字母維持原樣
    var avatarInitials: String {
        let words = split(whereSeparator: \.isWhitespace)
        guard let first = words.first?.first else {
            return ""
        }
        if String(first).contains(/^[\p{Script=Han}\p{Script=Hiragana}\p{Script=Katakana}\p{Script=Hangul}\p{Script=Bopomofo}\p{Script=Arabic}]/) {
            return String(first)
        }
        return words
            .prefix(2)
            .compactMap { $0.first }
            .map { String($0).contains(/^\p{Script=Georgian}/) ? String($0) : $0.uppercased() }
            .joined()
    }
}
