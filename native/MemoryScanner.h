#pragma once
#include <cstdint>
#include <vector>

namespace JennyOfficialHub {
    class MemoryScanner {
    public:
        static uintptr_t FindPattern(const char* module, const char* pattern);
        static void PatchMemory(uintptr_t address, const std::vector<uint8_t>& bytes);
    };
}
