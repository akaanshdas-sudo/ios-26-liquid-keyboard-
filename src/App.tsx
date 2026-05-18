import React from 'react';

export default function App() {
  return (
    <div className="min-h-screen bg-slate-900 text-white font-sans p-8">
      <div className="max-w-4xl mx-auto">
        <header className="mb-12">
          <h1 className="text-4xl font-bold mb-2 font-display tracking-tight bg-gradient-to-r from-blue-400 to-purple-500 bg-clip-text text-transparent">
            iOS 26 Glass Keyboard
          </h1>
          <p className="text-slate-400">Android IME (Kotlin + Jetpack Compose)</p>
        </header>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-8">
          <div className="bg-white/5 border border-white/10 rounded-2xl p-6 backdrop-blur-xl">
            <h2 className="text-xl font-semibold mb-4">Project Overview</h2>
            <ul className="space-y-3 text-slate-300">
              <li className="flex items-center gap-2">
                <span className="w-2 h-2 rounded-full bg-green-400"></span>
                Full QWERTY Layout
              </li>
              <li className="flex items-center gap-2">
                <span className="w-2 h-2 rounded-full bg-blue-400"></span>
                Real RenderEffect Blur
              </li>
              <li className="flex items-center gap-2">
                <span className="w-2 h-2 rounded-full bg-purple-400"></span>
                Offline Prediction Engine
              </li>
              <li className="flex items-center gap-2">
                <span className="w-2 h-2 rounded-full bg-yellow-400"></span>
                Customizable Transparency
              </li>
            </ul>
          </div>

          <div className="bg-white/5 border border-white/10 rounded-2xl p-6 backdrop-blur-xl flex flex-col justify-center items-center">
            <div className="w-32 h-32 bg-gradient-to-br from-blue-500 to-purple-600 rounded-3xl shadow-2xl flex items-center justify-center mb-4">
              <span className="text-4xl">K</span>
            </div>
            <p className="text-sm text-slate-400 text-center">
              The full Android project files are generated in the sidebar. Ready for compilation in Android Studio.
            </p>
          </div>
        </div>

        <section className="mt-12">
          <h3 className="text-lg font-medium mb-6">Technical Stack</h3>
          <div className="flex flex-wrap gap-4">
            <span className="px-4 py-2 bg-slate-800 rounded-full text-xs">Kotlin 1.9</span>
            <span className="px-4 py-2 bg-slate-800 rounded-full text-xs">Jetpack Compose</span>
            <span className="px-4 py-2 bg-slate-800 rounded-full text-xs">Android SDK 34</span>
            <span className="px-4 py-2 bg-slate-800 rounded-full text-xs">MVVM Architecture</span>
          </div>
        </section>
      </div>
    </div>
  );
}
