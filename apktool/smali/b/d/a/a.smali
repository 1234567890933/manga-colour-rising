.class public Lb/d/a/a;
.super La/a/a/a$a;
.source ""


# instance fields
.field public b:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lb/d/a/b;)V
    .locals 1

    invoke-direct {p0}, La/a/a/a$a;-><init>()V

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, Lb/d/a/a;->b:Landroid/os/Handler;

    return-void
.end method
