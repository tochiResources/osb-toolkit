cmake_minimum_required(VERSION 3.20)
project(osbtk VERSION 0.21.3 LANGUAGES CXX)

include(GNUInstallDirs)
include(CMakePackageConfigHelpers)

add_library(osbtk INTERFACE)
add_library(osbtk::osbtk ALIAS osbtk)
target_compile_features(osbtk INTERFACE cxx_std_17)
target_include_directories(osbtk INTERFACE
    $<BUILD_INTERFACE:${CMAKE_CURRENT_SOURCE_DIR}>
    $<INSTALL_INTERFACE:${CMAKE_INSTALL_INCLUDEDIR}>
)

install(FILES osbtk.hpp osbtk_sdk.hpp osbtk_osb_client.hpp
    DESTINATION ${CMAKE_INSTALL_INCLUDEDIR})
install(DIRECTORY osbtk DESTINATION ${CMAKE_INSTALL_INCLUDEDIR})
file(GLOB OSBTK_NATIVE_LIBRARIES "${CMAKE_CURRENT_SOURCE_DIR}/lib/*")
if(OSBTK_NATIVE_LIBRARIES)
    install(FILES ${OSBTK_NATIVE_LIBRARIES} DESTINATION ${CMAKE_INSTALL_LIBDIR})
endif()
if(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/LICENSE")
    install(FILES "${CMAKE_CURRENT_SOURCE_DIR}/LICENSE"
        DESTINATION ${CMAKE_INSTALL_DATAROOTDIR}/doc/osbtk)
elseif(EXISTS "${CMAKE_CURRENT_SOURCE_DIR}/../../LICENSE")
    install(FILES "${CMAKE_CURRENT_SOURCE_DIR}/../../LICENSE"
        DESTINATION ${CMAKE_INSTALL_DATAROOTDIR}/doc/osbtk)
endif()
install(TARGETS osbtk EXPORT osbtkTargets)
install(EXPORT osbtkTargets
    FILE osbtkTargets.cmake
    NAMESPACE osbtk::
    DESTINATION ${CMAKE_INSTALL_LIBDIR}/cmake/osbtk)

configure_package_config_file(
    ${CMAKE_CURRENT_SOURCE_DIR}/cmake/osbtkConfig.cmake.in
    ${CMAKE_CURRENT_BINARY_DIR}/osbtkConfig.cmake
    INSTALL_DESTINATION ${CMAKE_INSTALL_LIBDIR}/cmake/osbtk)
write_basic_package_version_file(
    ${CMAKE_CURRENT_BINARY_DIR}/osbtkConfigVersion.cmake
    VERSION ${PROJECT_VERSION}
    COMPATIBILITY SameMajorVersion)
install(FILES
    ${CMAKE_CURRENT_BINARY_DIR}/osbtkConfig.cmake
    ${CMAKE_CURRENT_BINARY_DIR}/osbtkConfigVersion.cmake
    DESTINATION ${CMAKE_INSTALL_LIBDIR}/cmake/osbtk)
