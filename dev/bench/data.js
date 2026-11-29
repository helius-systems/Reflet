window.BENCHMARK_DATA = {
  "lastUpdate": 1795911664432,
  "repoUrl": "https://github.com/helius-systems/Reflet",
  "entries": {
    "Reflet Benchmarks": [
      {
        "commit": {
          "author": {
            "name": "Samuel Beausoleil",
            "username": "SBeausoleil",
            "email": "sbeausoleil_dev@hotmail.com"
          },
          "committer": {
            "name": "GitHub",
            "username": "web-flow",
            "email": "noreply@github.com"
          },
          "id": "5c7ef1899fad6e0f5ec5015277fe0a99690820df",
          "message": "Add index page to README",
          "timestamp": "2026-11-29T00:12:14Z",
          "url": "https://github.com/helius-systems/Reflet/commit/5c7ef1899fad6e0f5ec5015277fe0a99690820df"
        },
        "date": 1795911664075,
        "tool": "jmh",
        "benches": [
          {
            "name": "systems.helius.reflet.reflection.ClassInspectorBenchmark.getAllFieldsHierarchical_cached",
            "value": 0.000003779451410902514,
            "unit": "ms/op",
            "extra": "iterations: 2\nforks: 1\nthreads: 1"
          },
          {
            "name": "systems.helius.reflet.reflection.ClassInspectorBenchmark.getAllFieldsHierarchical_noCache",
            "value": 0.0001577442106244656,
            "unit": "ms/op",
            "extra": "iterations: 2\nforks: 1\nthreads: 1"
          },
          {
            "name": "systems.helius.reflet.reflection.LookupManagerBenchmark.resolveAccessibleCached",
            "value": 4.14971615459219,
            "unit": "ns/op",
            "extra": "iterations: 2\nforks: 1\nthreads: 1"
          },
          {
            "name": "systems.helius.reflet.reflection.LookupManagerBenchmark.resolveDenied",
            "value": 24.628586566844017,
            "unit": "ns/op",
            "extra": "iterations: 2\nforks: 1\nthreads: 1"
          },
          {
            "name": "systems.helius.reflet.reflection.ObjectInspectorBenchmark.seekAllReachableStrings",
            "value": 0.5229748985485652,
            "unit": "ms/op",
            "extra": "iterations: 2\nforks: 1\nthreads: 1"
          }
        ]
      }
    ]
  }
}