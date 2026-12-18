cmake_minimum_required(VERSION 3.15)
project(JennyOfficialHubNative)

set(CMAKE_CXX_STANDARD 17)

add_library(JennyOfficialHubNative SHARED
    RenderHook.cpp
    MemoryScanner.cpp
)

target_include_directories(JennyOfficialHubNative PRIVATE ${CMAKE_CURRENT_SOURCE_DIR})
