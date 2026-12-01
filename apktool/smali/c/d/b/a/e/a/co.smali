.class public final synthetic Lc/d/b/a/e/a/co;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ao;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ao;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/co;->b:Lc/d/b/a/e/a/ao;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/co;->b:Lc/d/b/a/e/a/ao;

    invoke-virtual {v0}, Lc/d/b/a/e/a/ao;->i()V

    return-void
.end method
