//
//  LKInitialsTests.swift
//  LeoKitTests
//
//  Created by Leo Ho on 2026/12/24.
//

import Testing

@testable import LeoKit

/// 頭像首字的單元測試
///
/// - Note: 三端用同一組名字與預期值，改其中一端時另外兩端要一起改
struct LKInitialsTests {

    // MARK: - Tests

    @Test(arguments: [
        ("林怡君", "林"),
        ("さくら", "さ"),
        ("김민준", "김"),
        ("𠮷田 太郎", "𠮷"),
        ("Leo Ho", "LH"),
        ("Élodie Martin", "ÉM"),
        ("Иван Петров", "ИП"),
        ("🐱 Cat", "🐱C"),
        ("ܡܪܝܡ ܝܘܣܦ", "ܡ"),
        ("\u{200F}محمد علي", "م"),
        ("Leo \u{200E}Ho", "LH"),
        ("محمد علي", "م"),
        ("გია ბერ", "გბ"),
        ("  leo\u{3000}ho  ", "LH"),
        (" ", ""),
        ("\u{2060}", ""),
    ])
    func avatarInitials_forEachScript_takesExpectedCharacters(name: String, expected: String) {
        // Given / When
        let initials = name.avatarInitials

        // Then
        #expect(initials == expected)
    }
}
