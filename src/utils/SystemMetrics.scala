package utils

import java.lang.management.ManagementFactory

object SystemMetrics:


  def memoryUsage(): String =

    val runtime =
      Runtime.getRuntime()

    val used =
      (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024)

    val total =
      runtime.totalMemory() / (1024 * 1024)

    val max =
      runtime.maxMemory() / (1024 * 1024)


    s"Memory Used: ${used}MB / ${total}MB (Max: ${max}MB)"



  def cpuUsage(): String =

    val osBean =
      ManagementFactory
        .getOperatingSystemMXBean()

    val cpu =
      osBean
        .getSystemLoadAverage()


    s"System Load Average: $cpu"