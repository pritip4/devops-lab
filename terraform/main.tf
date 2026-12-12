terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

# Uses your local Docker, so there is no cloud bill.
# On Windows set: host = "npipe:////./pipe/docker_engine"
provider "docker" {}

variable "external_port" {
  type    = number
  default = 8081
}

resource "docker_image" "app" {
  name = "devops-lab:tf"
  build {
    context = "${path.module}/../app"
  }
}

resource "docker_container" "app" {
  name  = "devops-lab-tf"
  image = docker_image.app.image_id
  ports {
    internal = 8080
    external = var.external_port
  }
}

output "url" {
  value = "http://localhost:${var.external_port}"
}
