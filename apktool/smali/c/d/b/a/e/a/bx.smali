.class public final synthetic Lc/d/b/a/e/a/bx;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/cx;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/cx;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/bx;->b:Lc/d/b/a/e/a/cx;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/bx;->b:Lc/d/b/a/e/a/cx;

    iget-object v0, v0, Lc/d/b/a/e/a/cx;->a:Lc/d/b/a/e/a/fx;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/fx;->d:Lc/d/b/a/e/a/kx;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/kx;->a()V

    return-void
.end method
