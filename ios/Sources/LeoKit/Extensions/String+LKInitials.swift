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
    /// - Note: 阿拉伯文這類連寫文字也只取一個字，相鄰字母會連在一起
    /// - Note: 喬治亞文的大寫只用於整段文字，首字母維持原樣
    var avatarInitials: String {
        let words = split(whereSeparator: \.isWhitespace)
            .map { String($0).droppingLeadingInvisibles }
            .filter { !$0.isEmpty }
        guard let first = words.first?.first else {
            return ""
        }
        if String(first).contains(#/^[\p{Script=Han}\p{Script=Hiragana}\p{Script=Katakana}\p{Script=Hangul}\p{Script=Bopomofo}\p{Script=Arabic}\p{Script=Syriac}\p{Script=Nko}\p{Script=Mongolian}\p{Script=Mandaic}]/#) {
            return String(first)
        }
        return words
            .prefix(2)
            .compactMap { $0.first }
            .map { String($0).contains(#/^\p{Script=Georgian}/#) ? String($0) : $0.uppercased() }
            .joined()
    }

    /// 去掉開頭的空白與隱形字元，從第一個看得見的字開始
    ///
    /// - Note: 從由右至左的 App 貼上的名字，開頭常帶看不見的方向標記
    var droppingLeadingInvisibles: String {
        String(UnicodeScalarView(unicodeScalars.drop {
            $0.properties.isWhitespace || $0.properties.generalCategory == .format
        }))
    }
}
