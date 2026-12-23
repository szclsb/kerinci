## CLANG

Declarations:

* Functions
  * void
    ```c
    VKAPI_ATTR void VKAPI_CALL vkGetPhysicalDeviceProperties(
        VkPhysicalDevice                            physicalDevice,
        VkPhysicalDeviceProperties*                 pProperties);
    ```
    <details>
      <summary>AST</summary>

      ```json
      {
        "kind": "CursorKind.FUNCTION_DECL",
        "spelling": "vkGetPhysicalDeviceProperties",
        "type": {
          "kind": "TypeKind.FUNCTIONPROTO",
          "const": false,
          "result": {
            "kind": "TypeKind.VOID",
            "const": false,
            "result": null,
            "ref": null
          },
          "ref": null
        },
        "result_type": {
          "kind": "TypeKind.VOID",
          "const": false,
          "result": null,
          "ref": null
        },
        "underlying_typedef_type": null,
        "children": [
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "physicalDevice",
            "type": {
              "kind": "TypeKind.ELABORATED",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkPhysicalDevice",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                  },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pProperties",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": false,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkPhysicalDeviceProperties",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          }
        ]
      }
      ```
    </details>  
  
  * const return
    ```c
    VKAPI_ATTR VkResult VKAPI_CALL vkCreateDevice(
        VkPhysicalDevice                            physicalDevice,
        const VkDeviceCreateInfo*                   pCreateInfo,
        const VkAllocationCallbacks*                pAllocator,
        VkDevice*                                   pDevice);
    ```
    <details>
      <summary>AST</summary>
      
      First child is return definition
      ```json
      {
        "kind": "CursorKind.FUNCTION_DECL",
        "spelling": "vkCreateDevice",
        "type": {
          "kind": "TypeKind.FUNCTIONPROTO",
          "const": false,
          "result": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "ref": null
        },
        "result_type": {
          "kind": "TypeKind.ELABORATED",
          "const": false,
          "result": null,
          "ref": null
        },
        "underlying_typedef_type": null,
        "children": [
          {
            "kind": "CursorKind.TYPE_REF",
            "spelling": "VkResult",
            "type": {
              "kind": "TypeKind.TYPEDEF",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "physicalDevice",
            "type": {
              "kind": "TypeKind.ELABORATED",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkPhysicalDevice",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pCreateInfo",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": true,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "VkDeviceCreateInfo",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pAllocator",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": true,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkAllocationCallbacks",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pDevice",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": false,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkDevice",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          }
        ]
      }
      ```
    </details>
  
  * pointer return
    ```c
    GLFWAPI GLFWwindow* glfwCreateWindow(int width, int height, const char* title, GLFWmonitor* monitor, GLFWwindow* share);
    ```
    <details>
      <summary>AST</summary>
      
      ```json
      {
        "kind": "CursorKind.FUNCTION_DECL",
        "spelling": "glfwCreateWindow",
        "type": {
          "kind": "TypeKind.FUNCTIONPROTO",
          "const": false,
          "result": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.ELABORATED",
              "const": false,
              "result": null,
              "ref": null
            }
          },
          "ref": null
        },
        "result_type": {
          "kind": "TypeKind.POINTER",
          "const": false,
          "result": null,
          "ref": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          }
        },
        "underlying_typedef_type": null,
        "children": [
          {
            "kind": "CursorKind.TYPE_REF",
            "spelling": "GLFWwindow",
            "type": {
              "kind": "TypeKind.TYPEDEF",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "width",
            "type": {
              "kind": "TypeKind.INT",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "height",
            "type": {
              "kind": "TypeKind.INT",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "title",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.CHAR_S",
                "const": true,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "monitor",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": false,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "GLFWmonitor",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "share",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": false,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "GLFWwindow",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          }
        ]
      }
      ```
    </details>

* Typedef
  * typedef simple
    ```c
    typedef unsigned long long uint64_t;
    ```
    <details>
      <summary>AST</summary>

      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "uint64_t",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.ULONGLONG",
          "const": false,
          "result": null,
          "ref": null
        },
        "children": []
      }
      ```
    </details>

  * typedef chain
    ```c
    typedef uint32_t VkFlags;
    typedef VkFlags VkDeviceCreateFlags;
    ```
    <details>
      <summary>AST</summary>
      
      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "VkDeviceCreateFlags",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.ELABORATED",
          "const": false,
          "result": null,
          "ref": null
        },
        "children": [
          {
            "kind": "CursorKind.TYPE_REF",
            "spelling": "VkFlags",
            "type": {
              "kind": "TypeKind.TYPEDEF",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          }
        ]
      }
      ```
    </details>

  * typedef enum
    ```c
    typedef enum VkImageType {
      VK_IMAGE_TYPE_1D = 0,
      VK_IMAGE_TYPE_2D = 1,
      VK_IMAGE_TYPE_3D = 2,
      VK_IMAGE_TYPE_MAX_ENUM = 0x7FFFFFFF
    } VkImageType;
    ```
    <details>
      <summary>AST</summary>

      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "VkImageType",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.ELABORATED",
          "const": false,
          "result": null,
          "ref": null
        },
        "children": [
          {
            "kind": "CursorKind.ENUM_DECL",
            "spelling": "VkImageType",
            "type": {
              "kind": "TypeKind.ENUM",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.ENUM_CONSTANT_DECL",
                "spelling": "VK_IMAGE_TYPE_1D",
                "type": {
                  "kind": "TypeKind.INT",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.INTEGER_LITERAL",
                    "spelling": "0",
                    "type": {
                      "kind": "TypeKind.INT",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              },
              {
                "kind": "CursorKind.ENUM_CONSTANT_DECL",
                "spelling": "VK_IMAGE_TYPE_2D",
                "type": {
                  "kind": "TypeKind.INT",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.INTEGER_LITERAL",
                    "spelling": "1",
                    "type": {
                      "kind": "TypeKind.INT",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              },
              {
                "kind": "CursorKind.ENUM_CONSTANT_DECL",
                "spelling": "VK_IMAGE_TYPE_3D",
                "type": {
                  "kind": "TypeKind.INT",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.INTEGER_LITERAL",
                    "spelling": "2",
                    "type": {
                      "kind": "TypeKind.INT",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              },
              {
                "kind": "CursorKind.ENUM_CONSTANT_DECL",
                "spelling": "VK_IMAGE_TYPE_MAX_ENUM",
                "type": {
                  "kind": "TypeKind.INT",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.INTEGER_LITERAL",
                    "spelling": "0x7FFFFFFF",
                    "type": {
                      "kind": "TypeKind.INT",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              }
            ]
          }
        ]
      }
      ```
    </details>
  * typedef struct
    ```c
    typedef struct VkExtent2D {
      uint32_t          width;
      uint32_t          height;
    } VkExtent2D;
    ```
    <details>
      <summary>AST</summary>

      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "VkExtent2D",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.ELABORATED",
          "const": false,
          "result": null,
          "ref": null
        },
        "children": [
          {
            "kind": "CursorKind.STRUCT_DECL",
            "spelling": "VkExtent2D",
            "type": {
              "kind": "TypeKind.RECORD",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.FIELD_DECL",
                "spelling": "width",
                "type": {
                  "kind": "TypeKind.ELABORATED",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.TYPE_REF",
                    "spelling": "uint32_t",
                    "type": {
                      "kind": "TypeKind.TYPEDEF",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              },
              {
                "kind": "CursorKind.FIELD_DECL",
                "spelling": "height",
                "type": {
                  "kind": "TypeKind.ELABORATED",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": [
                  {
                    "kind": "CursorKind.TYPE_REF",
                    "spelling": "uint32_t",
                    "type": {
                      "kind": "TypeKind.TYPEDEF",
                      "const": false,
                      "result": null,
                      "ref": null
                    },
                    "result_type": null,
                    "underlying_typedef_type": null,
                    "children": []
                  }
                ]
              }
            ]
          }
        ]
      }
      ```
    </details>

* Structs
  ```c
  typedef struct VkDeviceCreateInfo {
      VkStructureType                    sType;
      const void*                        pNext;
      VkDeviceCreateFlags                flags;
      uint32_t                           queueCreateInfoCount;
      const VkDeviceQueueCreateInfo*     pQueueCreateInfos;
      // enabledLayerCount is deprecated and should not be used
      uint32_t                           enabledLayerCount;
      // ppEnabledLayerNames is deprecated and should not be used
      const char* const*                 ppEnabledLayerNames;
      uint32_t                           enabledExtensionCount;
      const char* const*                 ppEnabledExtensionNames;
      const VkPhysicalDeviceFeatures*    pEnabledFeatures;
  } VkDeviceCreateInfo;
  ```
  <details>
    <summary>AST</summary>
    
    There are two declarations generated: Typedef with struct and struct only. For typedef, see above.
    ```json
    {
      "kind": "CursorKind.STRUCT_DECL",
      "spelling": "VkDeviceCreateInfo",
      "type": {
        "kind": "TypeKind.RECORD",
        "const": false,
        "result": null,
        "ref": null
      },
      "result_type": null,
      "underlying_typedef_type": null,
      "children": [
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "sType",
          "type": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "VkStructureType",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "pNext",
          "type": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.VOID",
              "const": true,
              "result": null,
              "ref": null
            }
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": []
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "flags",
          "type": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "VkDeviceCreateFlags",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "queueCreateInfoCount",
          "type": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "uint32_t",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "pQueueCreateInfos",
          "type": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.ELABORATED",
              "const": true,
              "result": null,
              "ref": null
            }
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "VkDeviceQueueCreateInfo",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "enabledLayerCount",
          "type": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "uint32_t",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "ppEnabledLayerNames",
          "type": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.POINTER",
              "const": true,
              "result": null,
              "ref": {
                "kind": "TypeKind.CHAR_S",
                "const": true,
                "result": null,
                "ref": null
              }
            }
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": []
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "enabledExtensionCount",
          "type": {
            "kind": "TypeKind.ELABORATED",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "uint32_t",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "ppEnabledExtensionNames",
          "type": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.POINTER",
              "const": true,
              "result": null,
              "ref": {
                "kind": "TypeKind.CHAR_S",
                "const": true,
                "result": null,
                "ref": null
              }
            }
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": []
        },
        {
          "kind": "CursorKind.FIELD_DECL",
          "spelling": "pEnabledFeatures",
          "type": {
            "kind": "TypeKind.POINTER",
            "const": false,
            "result": null,
            "ref": {
              "kind": "TypeKind.ELABORATED",
              "const": true,
              "result": null,
              "ref": null
            }
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.TYPE_REF",
              "spelling": "VkPhysicalDeviceFeatures",
              "type": {
                "kind": "TypeKind.TYPEDEF",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        }
      ]
    }
    ```
  </details>
  
* Enums
  ```c
  typedef enum VkFilter {
    VK_FILTER_NEAREST = 0,
    VK_FILTER_LINEAR = 1,
    VK_FILTER_CUBIC_EXT = 1000015000,
    VK_FILTER_CUBIC_IMG = VK_FILTER_CUBIC_EXT,
    VK_FILTER_MAX_ENUM = 0x7FFFFFFF
  } VkFilter;
  ```
  <details>
    <summary>AST</summary>
  
    There are two declarations generated: Typedef with enum and enum only. For typedef, see above.
    ```json
    {
      "kind": "CursorKind.ENUM_DECL",
      "spelling": "VkFilter",
      "type": {
        "kind": "TypeKind.ENUM",
        "const": false,
        "result": null,
        "ref": null
      },
      "result_type": null,
      "underlying_typedef_type": null,
      "children": [
        {
          "kind": "CursorKind.ENUM_CONSTANT_DECL",
          "spelling": "VK_FILTER_NEAREST",
          "type": {
            "kind": "TypeKind.INT",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.INTEGER_LITERAL",
              "spelling": "0",
              "type": {
                "kind": "TypeKind.INT",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.ENUM_CONSTANT_DECL",
          "spelling": "VK_FILTER_LINEAR",
          "type": {
            "kind": "TypeKind.INT",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.INTEGER_LITERAL",
              "spelling": "1",
              "type": {
                "kind": "TypeKind.INT",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.ENUM_CONSTANT_DECL",
          "spelling": "VK_FILTER_CUBIC_EXT",
          "type": {
            "kind": "TypeKind.INT",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.INTEGER_LITERAL",
              "spelling": "1000015000",
              "type": {
                "kind": "TypeKind.INT",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.ENUM_CONSTANT_DECL",
          "spelling": "VK_FILTER_CUBIC_IMG",
          "type": {
            "kind": "TypeKind.INT",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.DECL_REF_EXPR",
              "spelling": "VK_FILTER_CUBIC_EXT",
              "type": {
                "kind": "TypeKind.INT",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        },
        {
          "kind": "CursorKind.ENUM_CONSTANT_DECL",
          "spelling": "VK_FILTER_MAX_ENUM",
          "type": {
            "kind": "TypeKind.INT",
            "const": false,
            "result": null,
            "ref": null
          },
          "result_type": null,
          "underlying_typedef_type": null,
          "children": [
            {
              "kind": "CursorKind.INTEGER_LITERAL",
              "spelling": "0x7FFFFFFF",
              "type": {
                "kind": "TypeKind.INT",
                "const": false,
                "result": null,
                "ref": null
              },
              "result_type": null,
              "underlying_typedef_type": null,
              "children": []
            }
          ]
        }
      ]
    }
    ```
  </details>

* Flag Bits
  ```c
  typedef enum VkCommandPoolCreateFlagBits {
    VK_COMMAND_POOL_CREATE_TRANSIENT_BIT = 1,             // 0x00000001
    VK_COMMAND_POOL_CREATE_RESET_COMMAND_BUFFER_BIT = 2,  // 0x00000010
    VK_COMMAND_POOL_CREATE_PROTECTED_BIT = 4,             // 0x00000100
    VK_COMMAND_POOL_CREATE_FLAG_BITS_MAX_ENUM = 0x7FFFFFFF
  } VkCommandPoolCreateFlagBits;
  //typedef VkFlags VkCommandPoolCreateFlags;             // <- used in functions
  ```
  <details>
    <summary>AST</summary>
    
    See typedef enum.
  </details>

* Functionproto
  * void
    ```c
    typedef void (VKAPI_PTR *PFN_vkVoidFunction)(void);
    ```
    <details>
      <summary>AST</summary>
      
      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "PFN_vkVoidFunction",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.POINTER",
          "const": false,
          "result": null,
          "ref": {
            "kind": "TypeKind.FUNCTIONPROTO",
            "const": false,
            "result": {
              "kind": "TypeKind.VOID",
              "const": false,
              "result": null,
              "ref": null
            },
            "ref": null
          }
        },
        "children": []
      }
      ```
    </details>
  * complex
    ```c
    typedef VkResult (VKAPI_PTR *PFN_vkCreateDebugUtilsMessengerEXT)(VkInstance instance, const VkDebugUtilsMessengerCreateInfoEXT* pCreateInfo, const VkAllocationCallbacks* pAllocator, VkDebugUtilsMessengerEXT* pMessenger);
    ```
    <details>
      <summary>AST</summary>

      ```json
      {
        "kind": "CursorKind.TYPEDEF_DECL",
        "spelling": "PFN_vkCreateDebugUtilsMessengerEXT",
        "type": {
          "kind": "TypeKind.TYPEDEF",
          "const": false,
          "result": null,
          "ref": null
        },
        "result_type": null,
        "underlying_typedef_type": {
          "kind": "TypeKind.POINTER",
          "const": false,
          "result": null,
          "ref": {
            "kind": "TypeKind.FUNCTIONPROTO",
            "const": false,
            "result": {
              "kind": "TypeKind.ELABORATED",
              "const": false,
              "result": null,
              "ref": null
            },
            "ref": null
          }
        },
        "children": [
          {
            "kind": "CursorKind.TYPE_REF",
            "spelling": "VkResult",
            "type": {
              "kind": "TypeKind.TYPEDEF",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": []
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "instance",
            "type": {
              "kind": "TypeKind.ELABORATED",
              "const": false,
              "result": null,
              "ref": null
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkInstance",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pCreateInfo",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": true,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkDebugUtilsMessengerCreateInfoEXT",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pAllocator",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": true,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkAllocationCallbacks",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          },
          {
            "kind": "CursorKind.PARM_DECL",
            "spelling": "pMessenger",
            "type": {
              "kind": "TypeKind.POINTER",
              "const": false,
              "result": null,
              "ref": {
                "kind": "TypeKind.ELABORATED",
                "const": false,
                "result": null,
                "ref": null
              }
            },
            "result_type": null,
            "underlying_typedef_type": null,
            "children": [
              {
                "kind": "CursorKind.TYPE_REF",
                "spelling": "VkDebugUtilsMessengerEXT",
                "type": {
                  "kind": "TypeKind.TYPEDEF",
                  "const": false,
                  "result": null,
                  "ref": null
                },
                "result_type": null,
                "underlying_typedef_type": null,
                "children": []
              }
            ]
          }
        ]
      }
      ```
    </details>