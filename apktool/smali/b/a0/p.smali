.class public interface abstract Lb/a0/p;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/a0/p$b;
    }
.end annotation


# static fields
.field public static final a:Lb/a0/p$b$c;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation
.end field

.field public static final b:Lb/a0/p$b$b;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SyntheticAccessor"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lb/a0/p$b$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lb/a0/p$b$c;-><init>(Lb/a0/p$a;)V

    sput-object v0, Lb/a0/p;->a:Lb/a0/p$b$c;

    new-instance v0, Lb/a0/p$b$b;

    invoke-direct {v0, v1}, Lb/a0/p$b$b;-><init>(Lb/a0/p$a;)V

    sput-object v0, Lb/a0/p;->b:Lb/a0/p$b$b;

    return-void
.end method
