.class public final synthetic Lc/d/b/a/e/a/u91;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/v91;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/w91;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    invoke-direct {v0, v1}, Lc/d/b/a/e/a/w91;-><init>(Lorg/json/JSONObject;)V

    return-object v0
.end method
