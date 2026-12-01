.class public final synthetic Lc/d/b/a/f/b/h1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/f/b/j3;


# static fields
.field public static final a:Lc/d/b/a/f/b/j3;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/f/b/h1;

    invoke-direct {v0}, Lc/d/b/a/f/b/h1;-><init>()V

    sput-object v0, Lc/d/b/a/f/b/h1;->a:Lc/d/b/a/f/b/j3;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lc/d/b/a/f/b/r;->a:Ljava/util/List;

    sget-object v0, Lc/d/b/a/e/d/db;->c:Lc/d/b/a/e/d/db;

    invoke-virtual {v0}, Lc/d/b/a/e/d/db;->zza()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/d/cb;

    invoke-interface {v0}, Lc/d/b/a/e/d/cb;->zza()Z

    move-result v0

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
