.class public final Lc/d/b/a/e/a/jb;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/fn;


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/hb;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hb;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/jb;->a:Lc/d/b/a/e/a/hb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()V
    .locals 1

    const-string v0, "Rejecting reference for JS Engine."

    invoke-static {v0}, Lb/v/c;->w0(Ljava/lang/String;)V

    iget-object v0, p0, Lc/d/b/a/e/a/jb;->a:Lc/d/b/a/e/a/hb;

    invoke-virtual {v0}, Lc/d/b/a/e/a/kn;->b()V

    return-void
.end method
