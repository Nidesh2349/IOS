import SwiftUI

struct ContentView: View {
    // Cards are numbered 0 to 51
    @State private var playerCard = 0
    @State private var cpuCard = 14
    @State private var playerScore = 0
    @State private var cpuScore = 0

    var body: some View {
        ZStack {
            // Change the background colour here
            Color(red: 0.08, green: 0.13, blue: 0.28).ignoresSafeArea()

            VStack(spacing: 40) {   // space between sections
                Text("Card War")
                    .font(.largeTitle.bold())

                HStack(spacing: 24) {
                    card(playerCard)
                    card(cpuCard)
                }

                Button("Deal", action: deal)
                    .font(.title.bold())
                    .buttonStyle(.borderedProminent)
                    .tint(.orange)

                HStack(spacing: 80) {
                    score("Player", playerScore)
                    score("CPU", cpuScore)
                }
            }
            .foregroundStyle(.white)
        }
    }

    private func card(_ number: Int) -> some View {
        let ranks = ["2","3","4","5","6","7","8","9","10","J","Q","K","A"]
        let suits = ["\u{2660}\u{FE0E}", "\u{2665}\u{FE0E}", "\u{2666}\u{FE0E}", "\u{2663}\u{FE0E}"]
        let suit = number / 13

        return VStack {
            Text(ranks[number % 13])
            Text(suits[suit])
        }
        .font(.system(size: 48, weight: .bold))
        .foregroundStyle(suit == 1 || suit == 2 ? .red : .black)
        .frame(width: 130, height: 190)   // card size
        .background(.white)
        .cornerRadius(12)
    }

    private func score(_ name: String, _ points: Int) -> some View {
        VStack(spacing: 8) {
            Text(name).font(.headline)
            Text("\(points)").font(.largeTitle)
        }
    }

    private func deal() {
        // Pick two different cards
        let cards = Array((0..<52).shuffled().prefix(2))
        playerCard = cards[0]
        cpuCard = cards[1]

        // Higher rank wins, a tie gives no point
        if playerCard % 13 > cpuCard % 13 {
            playerScore += 1
        } else if cpuCard % 13 > playerCard % 13 {
            cpuScore += 1
        }
    }
}
