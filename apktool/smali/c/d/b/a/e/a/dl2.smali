.class public final synthetic Lc/d/b/a/e/a/dl2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/hl2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hl2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dl2;->b:Lc/d/b/a/e/a/hl2;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/dl2;->b:Lc/d/b/a/e/a/hl2;

    const/4 v1, 0x3

    .line 1
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/hl2;->e(I)V

    return-void
.end method
