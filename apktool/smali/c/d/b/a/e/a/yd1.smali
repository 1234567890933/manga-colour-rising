.class public final synthetic Lc/d/b/a/e/a/yd1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ce1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ce1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yd1;->b:Lc/d/b/a/e/a/ce1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/yd1;->b:Lc/d/b/a/e/a/ce1;

    iget-object v0, v0, Lc/d/b/a/e/a/ce1;->c:Lc/d/b/a/e/a/de1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/de1;->d:Lc/d/b/a/e/a/m21;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/e/a/m21;->m()V

    return-void
.end method
