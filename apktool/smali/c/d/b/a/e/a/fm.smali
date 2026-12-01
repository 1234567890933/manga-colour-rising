.class public final Lc/d/b/a/e/a/fm;
.super Ljava/lang/Thread;
.source ""


# instance fields
.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/fm;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/sm;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/sm;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lc/d/b/a/e/a/fm;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lc/d/b/a/e/a/sm;->g(Ljava/lang/String;)V

    return-void
.end method
