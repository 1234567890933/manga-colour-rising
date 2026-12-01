.class public final synthetic Lc/d/b/a/e/a/cc1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/gc1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/gc1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cc1;->b:Lc/d/b/a/e/a/gc1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/cc1;->b:Lc/d/b/a/e/a/gc1;

    const/4 v1, 0x5

    .line 1
    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/gc1;->D3(I)V

    return-void
.end method
