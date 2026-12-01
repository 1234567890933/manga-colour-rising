.class public Lb/p/q;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/p/q$a;
    }
.end annotation


# instance fields
.field public final a:Lb/p/h;

.field public final b:Landroid/os/Handler;

.field public c:Lb/p/q$a;


# direct methods
.method public constructor <init>(Lb/p/g;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb/p/h;

    invoke-direct {v0, p1}, Lb/p/h;-><init>(Lb/p/g;)V

    iput-object v0, p0, Lb/p/q;->a:Lb/p/h;

    new-instance p1, Landroid/os/Handler;

    invoke-direct {p1}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lb/p/q;->b:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final a(Lb/p/d$a;)V
    .locals 2

    iget-object v0, p0, Lb/p/q;->c:Lb/p/q$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lb/p/q$a;->run()V

    :cond_0
    new-instance v0, Lb/p/q$a;

    iget-object v1, p0, Lb/p/q;->a:Lb/p/h;

    invoke-direct {v0, v1, p1}, Lb/p/q$a;-><init>(Lb/p/h;Lb/p/d$a;)V

    iput-object v0, p0, Lb/p/q;->c:Lb/p/q$a;

    iget-object p1, p0, Lb/p/q;->b:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    return-void
.end method
