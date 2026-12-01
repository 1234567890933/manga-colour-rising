.class public abstract Lb/m/b/z;
.super Lb/m/b/v;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lb/m/b/v;"
    }
.end annotation


# instance fields
.field public final b:Landroid/app/Activity;

.field public final c:Landroid/content/Context;

.field public final d:Landroid/os/Handler;

.field public final e:Lb/m/b/c0;


# direct methods
.method public constructor <init>(Lb/m/b/p;)V
    .locals 2

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 1
    invoke-direct {p0}, Lb/m/b/v;-><init>()V

    new-instance v1, Lb/m/b/d0;

    invoke-direct {v1}, Lb/m/b/d0;-><init>()V

    iput-object v1, p0, Lb/m/b/z;->e:Lb/m/b/c0;

    iput-object p1, p0, Lb/m/b/z;->b:Landroid/app/Activity;

    const-string v1, "context == null"

    invoke-static {p1, v1}, Lb/i/b/e;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lb/m/b/z;->c:Landroid/content/Context;

    const-string p1, "handler == null"

    invoke-static {v0, p1}, Lb/i/b/e;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, Lb/m/b/z;->d:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public abstract g()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation
.end method

.method public abstract h()Landroid/view/LayoutInflater;
.end method

.method public abstract k(Lb/m/b/m;)Z
.end method

.method public abstract l()V
.end method
